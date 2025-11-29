package com.hunter.enchants;

import com.hunter.enchants.api.CustomEnchant;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public class CraftingManager implements Listener {

    private final Main plugin;
    private final NamespacedKey BOOK_KEY;

    public CraftingManager(Main plugin) {
        this.plugin = plugin;
        // Essa chave precisa bater com a usada no BookCraftManager
        this.BOOK_KEY = new NamespacedKey(plugin, "mh_enchant_book_id");
    }

    @EventHandler
    public void onPrepareCraft(PrepareItemCraftEvent event) {
        ItemStack[] matrix = event.getInventory().getMatrix();
        
        ItemStack equipment = null;
        ItemStack customBook = null;

        // Procura na grid 3x3: 1 Equipamento + 1 Livro Nosso
        for (ItemStack item : matrix) {
            if (item == null || item.getType() == Material.AIR) continue;

            if (isCustomBook(item)) {
                if (customBook != null) return; // Mais de um livro? Cancela.
                customBook = item;
            } else if (isEquipment(item.getType())) {
                if (equipment != null) return; // Mais de um equip? Cancela.
                equipment = item;
            } else {
                return; // Tem item intruso (lixo) na bancada
            }
        }

        if (equipment != null && customBook != null) {
            // --- Lógica de Fusão ---
            
            // 1. Lê os dados do livro
            PersistentDataType<String, String> strType = PersistentDataType.STRING;
            PersistentDataType<Integer, Integer> intType = PersistentDataType.INTEGER;
            
            String enchantId = customBook.getItemMeta().getPersistentDataContainer().get(BOOK_KEY, strType);
            NamespacedKey lvlKey = new NamespacedKey(plugin, "mh_book_level");
            
            // Segurança: verifica se tem o nível salvo
            Integer levelObj = customBook.getItemMeta().getPersistentDataContainer().get(lvlKey, intType);
            int level = (levelObj != null) ? levelObj : 1;

            CustomEnchant enchant = plugin.getManager().getEnchant(enchantId);
            if (enchant == null) return; // Encantamento inválido ou removido

            // 2. Prepara o resultado
            ItemStack result = equipment.clone();
            ItemMeta meta = result.getItemMeta();
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            // Verifica se o item já tem esse encantamento em nível maior ou igual
            int currentLevel = meta.getPersistentDataContainer().getOrDefault(key, intType, 0);
            if (currentLevel >= level) return; 

            // 3. Aplica o novo nível (Técnico)
            meta.getPersistentDataContainer().set(key, intType, level);
            
            // 4. Aplica a Lore (Visual)
            List<String> lore = meta.hasLore() ? meta.getLore() : new ArrayList<>();
            // Remove linha antiga se houver (para atualizar de I para II, por exemplo)
            lore.removeIf(l -> l.contains(enchant.getDisplayName()));
            lore.add(enchant.getDisplayName() + " " + toRoman(level));
            meta.setLore(lore);
            
            result.setItemMeta(meta);
            event.getInventory().setResult(result);
        }
    }

    // Verifica se é um livro de encantamento do NOSSO plugin
    private boolean isCustomBook(ItemStack item) {
        if (item.getType() != Material.ENCHANTED_BOOK) return false;
        if (item.getItemMeta() == null) return false;
        return item.getItemMeta().getPersistentDataContainer().has(BOOK_KEY, PersistentDataType.STRING);
    }

    // Lista de itens que podem receber encantamentos
    private boolean isEquipment(Material mat) {
        String name = mat.name();
        return name.endsWith("_SWORD") || name.endsWith("_AXE") || 
               name.endsWith("_PICKAXE") || name.endsWith("_SPADE") || name.endsWith("_HOE") ||
               name.endsWith("_HELMET") || name.endsWith("_CHESTPLATE") || 
               name.endsWith("_LEGGINGS") || name.endsWith("_BOOTS") || 
               name.equals("BOW") || name.equals("CROSSBOW") || name.equals("TRIDENT") || 
               name.equals("ELYTRA") || name.equals("SHIELD");
    }

    private String toRoman(int n) {
        return switch (n) { case 1->"I"; case 2->"II"; case 3->"III"; case 4->"IV"; case 5->"V"; default->String.valueOf(n); };
    }
}
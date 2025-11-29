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

public class BookCraftManager implements Listener {

    private final Main plugin;

    public BookCraftManager(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onCraft(PrepareItemCraftEvent event) {
        ItemStack[] matrix = event.getInventory().getMatrix();

        int leatherCount = 0;
        int pageCount = 0;
        String firstPageId = null;

        // Varre os 9 slots da bancada
        for (ItemStack item : matrix) {
            if (item == null || item.getType() == Material.AIR) continue;

            if (item.getType() == Material.LEATHER) {
                leatherCount++;
            } 
            else if (item.getType() == Material.PAPER) {
                // É um papel, mas é uma PÁGINA NOSSA?
                String pageId = getPageId(item);
                if (pageId == null) return; // É papel normal, cancela o nosso craft

                // Verifica se é a primeira página ou se é igual às outras
                if (firstPageId == null) {
                    firstPageId = pageId;
                } else if (!firstPageId.equals(pageId)) {
                    return; // Tentou misturar página de Vampirismo com Blast. Cancela.
                }
                pageCount++;
            } 
            else {
                return; // Tem item intruso na bancada (pedra, madeira...)
            }
        }

        // A REGRA DE OURO: 3 Páginas + 1 Couro
        if (leatherCount == 1 && pageCount == 3 && firstPageId != null) {
            
            // Sucesso! Vamos criar o livro.
            CustomEnchant enchant = plugin.getManager().getEnchant(firstPageId);
            if (enchant == null) return;

            // Cria Nível 1 por padrão ao craftar
            ItemStack resultBook = createEnchantBook(enchant, 1); 
            event.getInventory().setResult(resultBook);
        }
    }

    // Lê o ID escondido na página usando a chave pública do PageLootManager
    private String getPageId(ItemStack item) {
        if (item.getItemMeta() == null) return null;
        NamespacedKey key = new NamespacedKey(plugin, PageLootManager.PAGE_KEY_ID);
        
        if (item.getItemMeta().getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
            return item.getItemMeta().getPersistentDataContainer().get(key, PersistentDataType.STRING);
        }
        return null;
    }

    // Cria o Livro Final
    private ItemStack createEnchantBook(CustomEnchant enchant, int level) {
        ItemStack book = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta meta = book.getItemMeta();
        
        meta.setDisplayName("§fLivro: " + enchant.getDisplayName() + " I");
        
        List<String> lore = new ArrayList<>();
        lore.add("§7" + enchant.getRarity().getName());
        lore.add(" ");
        lore.add("§eAplique este livro em um item");
        lore.add("§ena bancada de trabalho.");
        meta.setLore(lore);

        // Marca como livro oficial do plugin
        NamespacedKey idKey = new NamespacedKey(plugin, "mh_enchant_book_id");
        NamespacedKey lvlKey = new NamespacedKey(plugin, "mh_book_level");
        
        meta.getPersistentDataContainer().set(idKey, PersistentDataType.STRING, enchant.getId());
        meta.getPersistentDataContainer().set(lvlKey, PersistentDataType.INTEGER, level);

        book.setItemMeta(meta);
        return book;
    }
}
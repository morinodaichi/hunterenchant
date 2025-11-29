package com.hunter.enchants;

import com.hunter.enchants.api.CustomEnchant;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Monster;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PageLootManager implements Listener {

    private final Main plugin;
    private final Random random = new Random();
    
    // Chave pública para ser usada no BookCraftManager (receita)
    public static final String PAGE_KEY_ID = "mh_page_enchant_id";

    public PageLootManager(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMobKill(EntityDeathEvent event) {
        // Regra: Apenas Monstros (Zumbi, Esqueleto, Creeper...)
        if (!(event.getEntity() instanceof Monster)) return;

        // --- LÓGICA DE DROP CONFIGURÁVEL ---
        // Busca o valor 'drop-chance' na config. Se não existir, usa 0.05 (5%) como padrão.
        double chance = plugin.getConfig().getDouble("drop-chance", 0.05);

        if (random.nextDouble() > chance) return;
        // -----------------------------------

        // 1. Escolhe um encantamento aleatório da lista registrada no Main
        List<CustomEnchant> allEnchants = new ArrayList<>(plugin.getManager().getAllEnchants());
        
        // Segurança: Se não houver encantamentos registrados, não faz nada
        if (allEnchants.isEmpty()) return;
        
        CustomEnchant chosen = allEnchants.get(random.nextInt(allEnchants.size()));

        // 2. Cria a Folha (Página) com os dados do encantamento escolhido
        ItemStack page = createPage(chosen);

        // 3. Dropa no chão onde o mob morreu
        event.getDrops().add(page);
    }

    // Método auxiliar para criar a folha bonita com Lore e NBT
    public ItemStack createPage(CustomEnchant enchant) {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {
            // Nome: "Página de Vampirismo" (na cor da raridade)
            meta.setDisplayName(enchant.getRarity().getColor() + "Página de " + enchant.getName());

            List<String> lore = new ArrayList<>();
            lore.add("§7Fragmento de conhecimento antigo.");
            lore.add(" ");
            lore.add("§eReceita do Grimório:");
            lore.add("§f3x Páginas iguais");
            lore.add("§f1x Couro");
            meta.setLore(lore);

            // MARCA A PÁGINA: "Eu pertenço ao encantamento X"
            // Isso permite que o sistema de craft identifique qual livro criar
            NamespacedKey key = new NamespacedKey(plugin, PAGE_KEY_ID);
            meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, enchant.getId());

            item.setItemMeta(meta);
        }
        return item;
    }
}
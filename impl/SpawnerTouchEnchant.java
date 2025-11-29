package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;

public class SpawnerTouchEnchant extends CustomEnchant {

    public SpawnerTouchEnchant() {
        super("spawnertouch", "Spawner Touch", Rarity.LEGENDARY, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        Block block = event.getBlock();
        
        if (block.getType() == Material.SPAWNER) {
            event.setExpToDrop(0); // Sem XP fácil
            
            // Cria o item da gaiola
            ItemStack item = new ItemStack(Material.SPAWNER);
            BlockStateMeta meta = (BlockStateMeta) item.getItemMeta();
            
            if (meta != null) {
                // Copia o tipo de monstro da gaiola quebrada para o item
                CreatureSpawner currentSpawner = (CreatureSpawner) block.getState();
                CreatureSpawner newSpawner = (CreatureSpawner) meta.getBlockState();
                
                newSpawner.setSpawnedType(currentSpawner.getSpawnedType());
                meta.setBlockState(newSpawner);
                
                // Adiciona Lore pra ficar bonito
                java.util.List<String> lore = new java.util.ArrayList<>();
                lore.add("§7Tipo: §e" + currentSpawner.getSpawnedType().name());
                meta.setLore(lore);
                
                item.setItemMeta(meta);
            }
            
            block.getWorld().dropItemNaturally(block.getLocation(), item);
        }
    }
}
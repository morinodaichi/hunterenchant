package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class GeobreakerEnchant extends CustomEnchant {

    public GeobreakerEnchant() {
        super("geobreaker", "Geobreaker", Rarity.LEGENDARY, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        if (player.isSneaking()) return; // Shift desativa para ter precisão

        Block center = event.getBlock();
        ItemStack tool = player.getInventory().getItemInMainHand();
        
        // Quebra em área 3x3x3 ao redor do bloco central
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && y == 0 && z == 0) continue; // Pula o centro

                    Block target = center.getRelative(x, y, z);
                    
                    // Só quebra pedras, terras e minérios (evita quebrar bedrock ou baús)
                    if (isMineable(target.getType())) {
                        target.breakNaturally(tool);
                    }
                }
            }
        }
    }

    private boolean isMineable(Material mat) {
        String name = mat.name();
        return name.contains("STONE") || name.contains("ORE") || name.contains("DIRT") || 
               name.contains("GRASS") || name.contains("SAND") || name.contains("GRAVEL") || 
               name.contains("DEEPSLATE") || name.contains("NETHERRACK");
    }
}
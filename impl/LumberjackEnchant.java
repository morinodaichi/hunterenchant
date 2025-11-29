package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashSet;
import java.util.Set;

public class LumberjackEnchant extends CustomEnchant {

    public LumberjackEnchant() {
        super("lumberjack", "Lumberjack", Rarity.EPIC, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        if (player.isSneaking()) return;
        Block start = event.getBlock();
        
        // Verifica se é tora (LOG)
        if (!start.getType().name().contains("_LOG")) return;

        chopTree(start, start.getType(), player.getInventory().getItemInMainHand(), new HashSet<>());
    }

    private void chopTree(Block block, Material logType, ItemStack axe, Set<Block> visited) {
        if (visited.size() >= 100) return; // Limite de 100 toras para evitar lag
        if (visited.contains(block)) return;
        if (block.getType() != logType) return;

        visited.add(block);
        block.breakNaturally(axe);

        // Procura madeira APENAS para cima e lados (evita cortar o chão de madeira da casa para baixo)
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                for (int y = 0; y <= 1; y++) { // y=0 e y=1 (mesmo nivel e acima)
                    if (x == 0 && y == 0 && z == 0) continue;
                    chopTree(block.getRelative(x, y, z), logType, axe, visited);
                }
            }
        }
    }
}
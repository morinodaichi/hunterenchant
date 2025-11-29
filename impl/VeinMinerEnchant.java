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

public class VeinMinerEnchant extends CustomEnchant {

    public VeinMinerEnchant() {
        super("veinminer", "Vein Miner", Rarity.EPIC, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        if (player.isSneaking()) return;
        
        Block start = event.getBlock();
        String typeName = start.getType().name();

        // Só funciona em Minérios ou Madeiras
        if (!typeName.contains("ORE") && !typeName.contains("LOG")) return;

        breakRecursively(start, start.getType(), player.getInventory().getItemInMainHand(), new HashSet<>());
    }

    private void breakRecursively(Block block, Material type, ItemStack tool, Set<Block> visited) {
        // Limite de segurança: 32 blocos para não lagar o servidor (estava 32 no código original, mantive)
        if (visited.size() >= 32) return;
        if (visited.contains(block)) return;
        if (block.getType() != type) return;

        visited.add(block);
        block.breakNaturally(tool); // Dropa o item

        // Procura vizinhos
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && y == 0 && z == 0) continue;
                    breakRecursively(block.getRelative(x, y, z), type, tool, visited);
                }
            }
        }
    }
}
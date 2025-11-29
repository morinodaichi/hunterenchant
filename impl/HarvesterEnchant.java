package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class HarvesterEnchant extends CustomEnchant {

    public HarvesterEnchant() {
        super("harvester", "Harvester", Rarity.RARE, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        if (player.isSneaking()) return;
        if (!(event.getBlock().getBlockData() instanceof Ageable)) return;

        Block center = event.getBlock();
        ItemStack hoe = player.getInventory().getItemInMainHand();

        // Colheita em área 3x3 (apenas no mesmo nível Y)
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                if (x == 0 && z == 0) continue;

                Block target = center.getRelative(x, 0, z);
                if (target.getBlockData() instanceof Ageable) {
                    target.breakNaturally(hoe);
                }
            }
        }
    }
}
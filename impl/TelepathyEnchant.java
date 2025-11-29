package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;

public class TelepathyEnchant extends CustomEnchant {

    public TelepathyEnchant() {
        super("telepathy", "Telepathy", Rarity.RARE, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        if (player.getGameMode() == GameMode.CREATIVE) return;
        if (player.getInventory().firstEmpty() == -1) return; // Se inventário cheio, deixa cair no chão

        event.setDropItems(false); // Não deixa cair no chão
        
        // Pega o que droparia (considerando Fortuna/Silk Touch)
        Collection<ItemStack> drops = event.getBlock().getDrops(player.getInventory().getItemInMainHand());
        
        for (ItemStack drop : drops) {
            player.getInventory().addItem(drop);
        }
    }
}
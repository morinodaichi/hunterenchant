package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;

public class ExperienceBoost extends CustomEnchant {

    public ExperienceBoost() {
        super("expboost", "Experience Boost", Rarity.UNCOMMON, 3);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        int xp = event.getExpToDrop();
        if (xp > 0) {
            // Aumenta XP em 50% por nível
            double multiplier = 1.0 + (level * 0.5);
            event.setExpToDrop((int) (xp * multiplier));
        }
    }
}
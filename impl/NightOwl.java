package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class NightOwl extends CustomEnchant {

    public NightOwl() {
        super("nightowl", "Night Owl", Rarity.COMMON, 1);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Night Vision (300 ticks = 15s para evitar piscar quando estiver acabando)
        player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, false, false, false));
    }
}
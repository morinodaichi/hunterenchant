package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Tank extends CustomEnchant {

    public Tank() {
        super("tank", "Tank", Rarity.LEGENDARY, 2);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Resistance I ou II (Reduz dano percentual)
        player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 40, level - 1, false, false, false));
    }
}
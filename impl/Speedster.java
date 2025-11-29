package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Speedster extends CustomEnchant {

    public Speedster() {
        super("speedster", "Speedster", Rarity.RARE, 3);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 40, level - 1, false, false, false));
    }
}
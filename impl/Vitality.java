package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Vitality extends CustomEnchant {

    public Vitality() {
        super("vitality", "Vitality", Rarity.LEGENDARY, 2);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Regeneration
        player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 40, level - 1, false, false, false));
    }
}
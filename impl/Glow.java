package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Glow extends CustomEnchant {

    public Glow() {
        super("glow", "Glow", Rarity.COMMON, 1);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Efeito passivo: Brilho (Glowing)
        player.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 40, 0, false, false, false));
    }
}
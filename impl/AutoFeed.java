package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class AutoFeed extends CustomEnchant {

    public AutoFeed() {
        super("autofeed", "Auto Feed", Rarity.RARE, 1);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Saturação recupera fome rapidamente
        player.addPotionEffect(new PotionEffect(PotionEffectType.SATURATION, 40, 0, false, false, false));
    }
}
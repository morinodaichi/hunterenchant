package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class CloudJump extends CustomEnchant {

    public CloudJump() {
        super("cloudjump", "Cloud Jump", Rarity.RARE, 3);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Aplica Jump Boost continuamente
        // 40 ticks = 2 segundos (pra não ficar piscando)
        player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 40, level - 1, false, false, false));
    }
}
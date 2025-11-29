package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class AquaticLung extends CustomEnchant {

    public AquaticLung() {
        super("aquaticlung", "Aquatic Lung", Rarity.EPIC, 1);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Water Breathing + Conduit Power (Visão e Mineração na água)
        // 40 ticks = 2 segundos para manter o efeito sempre ativo sem piscar
        player.addPotionEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, 40, 0, false, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.CONDUIT_POWER, 40, 0, false, false, false));
    }
}
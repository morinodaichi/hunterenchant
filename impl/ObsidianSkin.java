package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ObsidianSkin extends CustomEnchant {

    public ObsidianSkin() {
        super("obsidianskin", "Obsidian Skin", Rarity.LEGENDARY, 1);
    }

    @Override
    public void onArmorTick(Player player, int level) {
        // Fire Resistance infinito
        player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 40, 0, false, false, false));
    }
    
    @Override
    public void onDefense(Player victim, int level, EntityDamageEvent event) {
        // Remove dano de magma block ou fogo residual
        if (event.getCause() == EntityDamageEvent.DamageCause.HOT_FLOOR || 
            event.getCause() == EntityDamageEvent.DamageCause.LAVA || 
            event.getCause() == EntityDamageEvent.DamageCause.FIRE_TICK) {
            event.setCancelled(true);
        }
    }
}
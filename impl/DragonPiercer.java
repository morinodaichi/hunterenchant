package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Sound;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;

public class DragonPiercer extends CustomEnchant {

    public DragonPiercer() {
        super("dragonpiercer", "Dragon Piercer", Rarity.LEGENDARY, 1);
    }

    @Override
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {
        if (event.getProjectile() instanceof Arrow) {
            Arrow arrow = (Arrow) event.getProjectile();
            
            // API Nativa do Spigot para perfuração
            arrow.setPierceLevel(127); // Atravessa tudo (Valor máximo)
            
            // Efeito visual de rastro de dragão
            arrow.setCritical(true);
            shooter.getWorld().playSound(shooter.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.5f, 1.5f);
        }
    }
}
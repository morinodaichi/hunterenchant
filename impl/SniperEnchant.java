package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;

public class SniperEnchant extends CustomEnchant {

    public SniperEnchant() {
        super("sniper", "Sniper", Rarity.EPIC, 1);
    }

    @Override
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {
        if (event.getProjectile() instanceof Arrow) {
            Arrow arrow = (Arrow) event.getProjectile();
            
            // Remove a gravidade (vai reto pra sempre)
            arrow.setGravity(false);
            
            // Dobra a velocidade (Raycast feeling)
            arrow.setVelocity(arrow.getVelocity().multiply(2.5));
            
            shooter.playSound(shooter.getLocation(), Sound.ENTITY_FIREWORK_ROCKET_LAUNCH, 1f, 0.5f);
            shooter.getWorld().spawnParticle(Particle.CLOUD, shooter.getEyeLocation(), 5, 0.1, 0.1, 0.1, 0.05);
        }
    }
}
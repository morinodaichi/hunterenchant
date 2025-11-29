package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;

public class FelyneLanding extends CustomEnchant {

    public FelyneLanding() {
        super("felynelanding", "Felyne Landing", Rarity.EPIC, 1);
    }

    @Override
    public void onDefense(Player victim, int level, EntityDamageEvent event) {
        // Se o dano for de queda
        if (event.getCause() == EntityDamageEvent.DamageCause.FALL) {
            event.setCancelled(true); // Anula 100%
            
            // Efeito visual de "pouso suave"
            victim.getWorld().spawnParticle(Particle.CLOUD, victim.getLocation(), 5, 0.5, 0.1, 0.5, 0.01);
            victim.playSound(victim.getLocation(), Sound.BLOCK_WOOL_STEP, 1f, 1f);
        }
    }
}
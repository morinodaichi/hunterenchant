package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.util.Vector;

public class MultishotEnchant extends CustomEnchant {

    public MultishotEnchant() {
        super("multishot_mh", "Shotgun", Rarity.LEGENDARY, 3); // Nome diferente do vanilla para evitar conflito
    }

    @Override
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {
        if (!(event.getProjectile() instanceof Arrow)) return;
        Arrow original = (Arrow) event.getProjectile();
        
        int arrows = level; // Nível 1 = +1 flecha, Nível 3 = +3 flechas
        
        for (int i = 0; i < arrows; i++) {
            Arrow extra = shooter.getWorld().spawn(original.getLocation(), Arrow.class);
            extra.setShooter(shooter);
            extra.setDamage(original.getDamage() * 0.5); // Flechas extras dão metade do dano
            
            // Matemática vetorial para espalhar (Cone)
            Vector velocity = original.getVelocity().clone();
            double spread = 0.15 * (i + 1);
            
            // Alterna esquerda/direita para criar o leque
            if (i % 2 == 0) {
                velocity.rotateAroundY(spread);
            } else {
                velocity.rotateAroundY(-spread);
            }
            extra.setVelocity(velocity);
        }
    }
}
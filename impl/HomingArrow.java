package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.util.Vector;

public class HomingArrow extends CustomEnchant {

    public HomingArrow() {
        super("homing", "Aim Assist", Rarity.UNCOMMON, 1);
    }

    @Override
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {
        double range = 20.0; // Procura inimigos em 20 blocos
        LivingEntity target = null;
        double minAngle = 0.95; // Tem que estar quase na mira (precisão)

        for (Entity e : shooter.getNearbyEntities(range, range, range)) {
            if (e instanceof LivingEntity && e != shooter) {
                Vector toTarget = e.getLocation().toVector().subtract(shooter.getEyeLocation().toVector());
                Vector direction = shooter.getEyeLocation().getDirection();
                
                // Verifica se está na frente do jogador (Produto Escalar)
                if (direction.normalize().dot(toTarget.normalize()) > minAngle) {
                    target = (LivingEntity) e;
                    break;
                }
            }
        }

        if (target != null) {
            // Ajusta a flecha para ir direto no alvo
            Vector velocity = target.getEyeLocation().toVector()
                    .subtract(shooter.getEyeLocation().toVector())
                    .normalize()
                    .multiply(event.getProjectile().getVelocity().length()); // Mantém a força original
            
            event.getProjectile().setVelocity(velocity);
            shooter.sendMessage("§a[Mira Travada!]");
        }
    }
}
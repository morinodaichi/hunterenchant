package com.hunter.enchants.impl;

import com.hunter.enchants.Main;
import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;

public class GrapplingHook extends CustomEnchant {

    public GrapplingHook() {
        super("grapple", "Grappling Hook", Rarity.EPIC, 1);
    }

    @Override
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {
        if (event.getProjectile() instanceof Arrow) {
            Arrow arrow = (Arrow) event.getProjectile();
            NamespacedKey key = new NamespacedKey(Main.getInstance(), "mh_arrow_" + getId());
            arrow.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, level);
        }
    }

    @Override
    public void onProjectileHit(ProjectileHitEvent event, int level) {
        if (!(event.getEntity().getShooter() instanceof Player)) return;
        Player shooter = (Player) event.getEntity().getShooter();

        // Cenário 1: Acertou Entidade -> Puxa a entidade pra mim
        if (event.getHitEntity() != null && event.getHitEntity() instanceof LivingEntity) {
            Entity victim = event.getHitEntity();
            Vector pull = shooter.getLocation().toVector().subtract(victim.getLocation().toVector()).normalize().multiply(1.5);
            victim.setVelocity(pull.add(new Vector(0, 0.5, 0))); // Puxa e joga pro ar um pouco
        } 
        // Cenário 2: Acertou Bloco -> Me puxa pro bloco
        else if (event.getHitBlock() != null) {
             Vector pull = event.getEntity().getLocation().toVector().subtract(shooter.getLocation().toVector()).normalize().multiply(1.8);
             shooter.setVelocity(pull.add(new Vector(0, 0.3, 0))); // Voa mlk
        }
    }
}
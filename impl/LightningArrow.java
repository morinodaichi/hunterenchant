package com.hunter.enchants.impl;

import com.hunter.enchants.Main;
import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataType;

public class LightningArrow extends CustomEnchant {

    public LightningArrow() {
        super("lightningarrow", "Lightning Bolt", Rarity.RARE, 1);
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
        // Chance de cair raio: 30%
        if (Math.random() < 0.3) {
            event.getEntity().getWorld().strikeLightning(event.getEntity().getLocation());
        }
    }
}
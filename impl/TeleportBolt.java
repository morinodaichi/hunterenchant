package com.hunter.enchants.impl;

import com.hunter.enchants.Main;
import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataType;

public class TeleportBolt extends CustomEnchant {

    public TeleportBolt() {
        super("teleportbolt", "Ender Bolt", Rarity.EPIC, 1);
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
        if (event.getEntity().getShooter() instanceof Player) {
            Player shooter = (Player) event.getEntity().getShooter();
            Location hitLoc = event.getEntity().getLocation();
            
            // Ajuste pra não ficar preso no chão (mantém a direção do olhar do player)
            hitLoc.setYaw(shooter.getLocation().getYaw());
            hitLoc.setPitch(shooter.getLocation().getPitch());
            
            shooter.teleport(hitLoc);
            shooter.playSound(hitLoc, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
        }
    }
}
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

public class ExplosiveArrow extends CustomEnchant {

    public ExplosiveArrow() {
        super("explosivearrow", "Explosive Coating", Rarity.RARE, 3);
    }

    @Override
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {
        if (event.getProjectile() instanceof Arrow) {
            // MARCA A FLECHA: "Eu sou explosiva nível X"
            Arrow arrow = (Arrow) event.getProjectile();
            NamespacedKey key = new NamespacedKey(Main.getInstance(), "mh_arrow_" + getId());
            arrow.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, level);
        }
    }

    @Override
    public void onProjectileHit(ProjectileHitEvent event, int level) {
        // EXPLODE NO IMPACTO
        float power = 1.0f + (level * 0.5f); // 1.5 a 2.5 de força (TNT é 4.0)
        // createExplosion(loc, força, botaFogo, quebraBloco)
        // Coloquei false/false para não destruir o mapa do server (segurança)
        event.getEntity().getWorld().createExplosion(event.getEntity().getLocation(), power, false, false);
    }
}
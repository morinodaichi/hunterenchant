package com.hunter.enchants.impl;

import com.hunter.enchants.Main;
import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class SleepArrow extends CustomEnchant {

    public SleepArrow() {
        super("sleeparrow", "Sleep Coating", Rarity.RARE, 2);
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
        if (event.getHitEntity() instanceof LivingEntity) {
            LivingEntity victim = (LivingEntity) event.getHitEntity();
            // Cegueira e Lentidão imitando sono
            int duration = 60 * level; // 3 a 6 segundos
            victim.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, duration, 0));
            victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, duration, 2));
        }
    }
}
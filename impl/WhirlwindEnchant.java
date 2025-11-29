package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.*;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class WhirlwindEnchant extends CustomEnchant {

    public WhirlwindEnchant() {
        super("whirlwind", "Whirlwind", Rarity.EPIC, 2);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        double aoeDamage = event.getDamage() * (0.3 * level); // 30% a 60% do dano original
        double range = 2.0 + level; // Raio de 3 a 4 blocos

        for (Entity nearby : victim.getNearbyEntities(range, 1, range)) {
            
            // 1. Regra básica: Tem que ser entidade viva e não pode ser o atacante nem a vítima original
            if (!(nearby instanceof LivingEntity) || nearby == attacker || nearby == victim) continue;

            LivingEntity target = (LivingEntity) nearby;

            // 2. Proteção de Pets (Tameables)
            if (target instanceof Tameable) {
                Tameable pet = (Tameable) target;
                if (pet.isTamed()) continue; // Ignora qualquer bicho domado (segurança máxima)
            }

            // 3. Proteção de Civis (Villagers e Armor Stands)
            if (target instanceof Villager || target instanceof ArmorStand) continue;

            // Aplica o dano
            target.damage(aoeDamage, attacker);
        }
    }
}
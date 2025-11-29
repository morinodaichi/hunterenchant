package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ArmorPierceEnchant extends CustomEnchant {

    public ArmorPierceEnchant() {
        super("armorpierce", "Armor Pierce", Rarity.RARE, 4);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // Ignora armadura adicionando dano "True Damage" extra
        // No Minecraft moderno, adicionar dano pós-cálculo é a melhor forma de simular pierce
        double extraTrueDamage = 2 * level; 
        
        // Aplica o dano extra somando ao evento original
        event.setDamage(event.getDamage() + extraTrueDamage);
    }
}
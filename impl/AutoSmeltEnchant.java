package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class AutoSmeltEnchant extends CustomEnchant {

    public AutoSmeltEnchant() {
        super("autosmelt", "Auto Smelt", Rarity.RARE, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        Block block = event.getBlock();
        Material dropType = null;

        // Tabela de conversão manual (simples e leve)
        switch (block.getType()) {
            case IRON_ORE:
            case DEEPSLATE_IRON_ORE:
            case RAW_IRON_BLOCK:
                dropType = Material.IRON_INGOT;
                break;
            case GOLD_ORE:
            case DEEPSLATE_GOLD_ORE:
            case RAW_GOLD_BLOCK:
                dropType = Material.GOLD_INGOT;
                break;
            case COPPER_ORE:
            case DEEPSLATE_COPPER_ORE:
                dropType = Material.COPPER_INGOT;
                break;
            case ANCIENT_DEBRIS:
                dropType = Material.NETHERITE_SCRAP;
                break;
            // Adicione mais aqui se quiser (Areia -> Vidro, Pedra -> Pedra Lisa)
        }

        if (dropType != null) {
            event.setDropItems(false); // Cancela drop original
            block.getWorld().dropItemNaturally(block.getLocation(), new ItemStack(dropType));
            // Dá um XPzinho extra pela "fundição"
            block.getWorld().spawn(block.getLocation(), ExperienceOrb.class).setExperience(2);
        }
    }
}
package com.hunter.enchants.impl;

import com.hunter.enchants.api.CustomEnchant;
import com.hunter.enchants.api.Rarity;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;

public class TunnelBoreEnchant extends CustomEnchant {

    public TunnelBoreEnchant() {
        super("tunnelbore", "Tunnel Bore", Rarity.EPIC, 1);
    }

    @Override
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {
        if (player.isSneaking()) return;

        Block current = event.getBlock();
        // Pega a direção que o player está olhando (Norte, Sul, Leste, Oeste)
        BlockFace face = player.getFacing(); 
        
        // Cava mais 2 blocos para frente na direção que o jogador está olhando
        for (int i = 1; i <= 2; i++) {
             Block next = current.getRelative(face, i); 
             
             // Não quebra bedrock (Hardness -1) ou blocos muito duros (obsidian é 50)
             // Garante que só quebra blocos mineráveis
             if (next.getType().getHardness() > 0 && next.getType().getHardness() < 50) { 
                 next.breakNaturally(player.getInventory().getItemInMainHand());
             }
        }
    }
}
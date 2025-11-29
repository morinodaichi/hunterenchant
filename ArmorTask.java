package com.hunter.enchants;

import com.hunter.enchants.api.CustomEnchant;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

public class ArmorTask extends BukkitRunnable {

    private final Main plugin;

    public ArmorTask(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            
            ItemStack[] armorContents = player.getInventory().getArmorContents();
            if (armorContents == null) continue;

            // Loopa pelas 4 peças (Bota, Calça, Peitoral, Capacete)
            for (ItemStack armor : armorContents) {
                
                // Verificações de segurança: Se é nulo, se é ar, ou se não tem Meta
                if (armor == null || armor.getType().isAir() || armor.getItemMeta() == null) continue;

                PersistentDataContainer container = armor.getItemMeta().getPersistentDataContainer();

                // Verifica se essa peça tem algum dos nossos encantamentos
                for (CustomEnchant enchant : plugin.getManager().getAllEnchants()) {
                    NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());
                    
                    if (container.has(key, PersistentDataType.INTEGER)) {
                        int level = container.get(key, PersistentDataType.INTEGER);
                        
                        // Executa o efeito passivo (Ex: Dar PotionEffect de Speed)
                        enchant.onArmorTick(player, level);
                    }
                }
            }
        }
    }
}
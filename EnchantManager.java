package com.hunter.enchants;

import com.hunter.enchants.api.CustomEnchant;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EnchantManager implements Listener {

    private final Main plugin;
    private final Map<String, CustomEnchant> enchants = new HashMap<>();

    public EnchantManager(Main plugin) {
        this.plugin = plugin;
    }

    public void register(CustomEnchant enchant) {
        enchants.put(enchant.getId(), enchant);
    }

    public CustomEnchant getEnchant(String id) {
        return enchants.get(id.toLowerCase());
    }

    public Collection<CustomEnchant> getAllEnchants() {
        return enchants.values();
    }

    // =========================================================================
    // 1. EVENTO DE COMBATE (ESPADAS / MACHADOS)
    // =========================================================================
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;

        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof LivingEntity)) return;

        Player player = (Player) event.getDamager();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item == null || item.getItemMeta() == null) return;

        PersistentDataContainer container = item.getItemMeta().getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                enchant.onAttack(player, (LivingEntity) event.getEntity(), level, event);
            }
        }
    }

    // =========================================================================
    // 2. EVENTO DE MINERAÇÃO
    // =========================================================================
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        if (event.isCancelled()) return;

        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item == null || item.getItemMeta() == null) return;

        PersistentDataContainer container = item.getItemMeta().getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                enchant.onBlockBreak(player, level, event);
            }
        }
    }

    // =========================================================================
    // 3. EVENTO DE ARQUEARIA (DISPARO)
    // =========================================================================
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onShoot(EntityShootBowEvent event) {
        if (event.isCancelled()) return;

        if (!(event.getEntity() instanceof Player)) return;

        Player player = (Player) event.getEntity();
        ItemStack bow = event.getBow();

        if (bow == null || bow.getItemMeta() == null) return;

        PersistentDataContainer container = bow.getItemMeta().getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                enchant.onShoot(player, level, event);
            }
        }
    }

    // =========================================================================
    // 4. EVENTO DE IMPACTO DE PROJÉTIL (CRÍTICO PARA ARCOS ESPECIAIS)
    // =========================================================================
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onProjectileHit(ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Arrow)) return;

        Arrow arrow = (Arrow) event.getEntity();
        PersistentDataContainer container = arrow.getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            // Nota: Flechas usam uma chave diferente ("mh_arrow_") para diferenciar do arco
            NamespacedKey key = new NamespacedKey(plugin, "mh_arrow_" + enchant.getId());

            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                enchant.onProjectileHit(event, level);
            }
        }
    }

    // =========================================================================
    // 5. EVENTO DE DEFESA (ARMADURAS)
    // =========================================================================
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDefense(EntityDamageEvent event) {
        if (event.isCancelled()) return;
        if (!(event.getEntity() instanceof Player)) return;

        Player victim = (Player) event.getEntity();

        // Verifica as 4 peças de armadura
        for (ItemStack armor : victim.getInventory().getArmorContents()) {
            if (armor == null || armor.getItemMeta() == null) continue;

            PersistentDataContainer container = armor.getItemMeta().getPersistentDataContainer();

            for (CustomEnchant enchant : enchants.values()) {
                NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

                if (container.has(key, PersistentDataType.INTEGER)) {
                    int level = container.get(key, PersistentDataType.INTEGER);
                    enchant.onDefense(victim, level, event);
                }
            }
        }
    }
}
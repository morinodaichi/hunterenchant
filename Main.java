package com.hunter.enchants;

import com.hunter.enchants.commands.GiveEnchantCommand;
import com.hunter.enchants.impl.*; // Puxa todos os encantamentos
import com.hunter.enchants.utils.Lang; // <--- Import do sistema de idiomas
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private static Main instance;
    private EnchantManager manager;

    @Override
    public void onEnable() {
        // 1. Instância Singleton
        instance = this;

        // 2. Configurações básicas (Gera o config.yml se não existir)
        saveDefaultConfig();

        // 3. Inicializa o Sistema de Idiomas (Gera/Carrega o lang.yml)
        Lang.init(this);

        // 4. Inicializa o "Cérebro" dos Encantamentos
        manager = new EnchantManager(this);
        
        // 5. Registra os Eventos de Combate/Mineração/Tiro
        getServer().getPluginManager().registerEvents(manager, this);

        // 6. Registra o comando administrativo
        if (getCommand("mhenchant") != null) {
            getCommand("mhenchant").setExecutor(new GiveEnchantCommand(this));
        }

        // 7. INICIALIZA A TAREFA DE ARMADURAS
        // Roda a cada 20 ticks (1 segundo) para aplicar efeitos passivos
        new ArmorTask(this).runTaskTimer(this, 0L, 20L);

        // =======================================================================
        // 8. SISTEMA DE ECONOMIA "MONSTER HUNTER"
        // =======================================================================
        
        // A. Drops: Mobs dropam "Páginas" (Chance definida na config.yml)
        getServer().getPluginManager().registerEvents(new PageLootManager(this), this);

        // B. Crafting: 3 Páginas + 1 Couro = Livro Encantado (Na Bancada)
        getServer().getPluginManager().registerEvents(new BookCraftManager(this), this);

        // C. Aplicação: Livro + Arma = Arma Encantada (Na Bancada)
        getServer().getPluginManager().registerEvents(new CraftingManager(this), this);

        // =======================================================================
        // ÁREA DE REGISTRO: TODOS OS 45 ENCANTAMENTOS
        // =======================================================================
        
        registerAllEnchants();

        getLogger().info(Lang.prefix() + "Caçada iniciada! Idioma carregado: " + getConfig().getString("language", "pt-br"));
    }

    @Override
    public void onDisable() {
        getLogger().info("⚔️ [Hunter Enchants] Plugin desligado.");
    }

    public static Main getInstance() {
        return instance;
    }

    public EnchantManager getManager() {
        return manager;
    }

    private void registerAllEnchants() {
        // --- GRUPO 1: ARMAS MELEE (15) ---
        manager.register(new BlastEnchant());
        manager.register(new VenomEnchant());
        manager.register(new ParalysisEnchant());
        manager.register(new FrostbiteEnchant());
        manager.register(new ThunderstrikeEnchant());
        manager.register(new BackstabEnchant());
        manager.register(new AerialAceEnchant());
        manager.register(new FirstStrikeEnchant());
        manager.register(new ExecutionerEnchant());
        manager.register(new GiantSlayerEnchant());
        manager.register(new VampirismEnchant());
        manager.register(new WhirlwindEnchant());
        manager.register(new ArmorPierceEnchant());
        manager.register(new DisarmEnchant());
        manager.register(new SharpnessKeeperEnchant());

        // --- GRUPO 2: ARQUEARIA (10) ---
        manager.register(new MultishotEnchant());
        manager.register(new SniperEnchant());
        manager.register(new ExplosiveArrow());
        manager.register(new HomingArrow());
        manager.register(new SleepArrow());
        manager.register(new DragonPiercer());
        manager.register(new TeleportBolt());
        manager.register(new LightningArrow());
        manager.register(new FlashBomb());
        manager.register(new GrapplingHook());

        // --- GRUPO 3: FERRAMENTAS & MINERAÇÃO (10) ---
        manager.register(new GeobreakerEnchant());
        manager.register(new VeinMinerEnchant());
        manager.register(new AutoSmeltEnchant());
        manager.register(new TelepathyEnchant());
        manager.register(new ExperienceBoost());
        manager.register(new LumberjackEnchant());
        manager.register(new ReplantEnchant());
        manager.register(new HarvesterEnchant());
        manager.register(new SpawnerTouchEnchant());
        manager.register(new TunnelBoreEnchant());

        // --- GRUPO 4: ARMADURAS & SOBREVIVÊNCIA (10) ---
        manager.register(new FelyneLanding());
        manager.register(new CloudJump());
        manager.register(new ObsidianSkin());
        manager.register(new Speedster());
        manager.register(new Tank());
        manager.register(new NightOwl());
        manager.register(new AquaticLung());
        manager.register(new Glow());
        manager.register(new AutoFeed());
        manager.register(new Vitality());
    }
}
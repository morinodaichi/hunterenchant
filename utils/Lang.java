package com.hunter.enchants.utils;

import com.hunter.enchants.Main;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.List;

public class Lang {

    private static YamlConfiguration langConfig;
    private static String currentLang;

    public static void init(Main plugin) {
        // Salva o lang.yml se não existir
        File langFile = new File(plugin.getDataFolder(), "lang.yml");
        if (!langFile.exists()) {
            plugin.saveResource("lang.yml", false);
        }

        langConfig = YamlConfiguration.loadConfiguration(langFile);
        
        // Pega o idioma definido, padrão é pt-br
        currentLang = langConfig.getString("language", "pt-br");
        plugin.getLogger().info("Carregando idioma: " + currentLang);
    }

    // Pega uma string simples
    public static String get(String path) {
        // Ex: pt-br.command.no-permission
        String fullPath = currentLang + "." + path;
        if (langConfig.contains(fullPath)) {
            return langConfig.getString(fullPath).replace("&", "§");
        }
        return "MISSING_LANG: " + path;
    }

    // Pega uma lista (Lore)
    public static List<String> getList(String path) {
        String fullPath = currentLang + "." + path;
        return langConfig.getStringList(fullPath);
    }
    
    // Pega o prefixo do plugin
    public static String prefix() {
        return get("prefix");
    }
}
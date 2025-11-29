package com.hunter.enchants.commands;

import com.hunter.enchants.Main;
import com.hunter.enchants.api.CustomEnchant;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class GiveEnchantCommand implements CommandExecutor, TabCompleter {

    private final Main plugin;

    public GiveEnchantCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cApenas jogadores podem usar este comando.");
            return true;
        }

        Player player = (Player) sender;

        // Permissão de admin definida no plugin.yml
        if (!player.hasPermission("mhenchant.admin")) {
            player.sendMessage("§cVocê não tem permissão para usar magias antigas.");
            return true;
        }

        // Validação básica: /mhenchant <nome> [nível]
        if (args.length < 1) {
            player.sendMessage("§eUso correto: §f/mhenchant <encantamento> [nível]");
            return true;
        }

        String enchantId = args[0].toLowerCase();
        int level = 1;

        // Se digitou o nível, tenta converter
        if (args.length >= 2) {
            try {
                level = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                player.sendMessage("§cNível inválido. Use um número inteiro (ex: 1, 3, 5).");
                return true;
            }
        }

        // Busca o encantamento no nosso sistema
        CustomEnchant enchant = plugin.getManager().getEnchant(enchantId);
        if (enchant == null) {
            player.sendMessage("§cEncantamento '" + enchantId + "' não encontrado.");
            return true;
        }

        // Verifica o item na mão
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType().isAir()) {
            player.sendMessage("§cVocê precisa segurar um item na mão principal!");
            return true;
        }

        // Aplica a mágica
        applyEnchant(item, enchant, level);
        player.sendMessage("§aEncantamento aplicado: " + enchant.getDisplayName() + " " + level);

        return true;
    }

    // Método que aplica o NBT (técnico) e a Lore (visual)
    private void applyEnchant(ItemStack item, CustomEnchant enchant, int level) {
        ItemMeta meta = item.getItemMeta();
        NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

        // 1. Aplica a tag técnica (PDC) para o plugin reconhecer
        meta.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, level);

        // 2. Atualiza a Lore visualmente
        List<String> lore = meta.hasLore() ? meta.getLore() : new ArrayList<>();
        
        // Remove linhas antigas desse mesmo encantamento para não duplicar (ex: Blast I -> Blast II)
        // Usamos o DisplayName (com cor) para garantir que removemos o certo
        String display = enchant.getDisplayName();
        lore.removeIf(line -> line.contains(display));

        // Adiciona a nova linha
        lore.add(display + " " + toRoman(level));
        
        meta.setLore(lore);
        item.setItemMeta(meta);
    }

    // Converte números para Romanos (I, II, III...)
    private String toRoman(int n) {
        return switch (n) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            case 6 -> "VI";
            case 7 -> "VII";
            case 8 -> "VIII";
            case 9 -> "IX";
            case 10 -> "X";
            default -> String.valueOf(n); // Se for muito alto, mostra o número mesmo
        };
    }

    // Auto-complete (TAB) para facilitar a vida
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            // Retorna lista de encantamentos filtrada pelo que o user já digitou
            List<String> enchants = plugin.getManager().getAllEnchants().stream()
                    .map(CustomEnchant::getId)
                    .collect(Collectors.toList());
            Collections.sort(enchants); // Ordena alfabeticamente
            return enchants;
        }
        if (args.length == 2) {
            // Sugestões de nível
            return List.of("1", "2", "3", "4", "5");
        }
        return Collections.emptyList();
    }
}
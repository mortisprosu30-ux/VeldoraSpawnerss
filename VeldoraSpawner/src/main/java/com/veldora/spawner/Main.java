package com.veldora.spawner;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class Main extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getCommand("velsp").setExecutor(this);
        // İsteğin üzerine özel açılış mesajı
        getServer().getConsoleSender().sendMessage(ChatColor.GREEN + "VeldoraNW Spawner Enabled by planksure");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;
        Player player = (Player) sender;

        if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            String mobType = args[1].toLowerCase();
            List<String> allowedMobs = getConfig().getStringList("spawner-types");

            if (allowedMobs.contains(mobType)) {
                player.sendMessage(ChatColor.GREEN + mobType + " spawneri basariyla verildi!");
                // Buraya oyuncuya spawner verme kodunu ekleyebilirsin
            } else {
                player.sendMessage(ChatColor.RED + "Hata: Bu mob turu desteklenmiyor!");
            }
            return true;
        }
        return false;
    }
}
package Dev.Mats.eldoriaHomes.commands;

import Dev.Mats.eldoriaHomes.EldoriaHomes;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.checkerframework.checker.nullness.qual.NonNull;

public class HomeCommand implements CommandExecutor {

    private final EldoriaHomes plugin;

    public HomeCommand(EldoriaHomes plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, String @NonNull [] args) {

        if(sender instanceof Player player){
            FileConfiguration config = plugin.getConfig();
            String uuid = player.getUniqueId().toString();
            Location location = config.getLocation(uuid);

            if(config.contains(uuid)) {
                player.teleport(location);
                player.sendMessage(ChatColor.GREEN + "Geteleporteerd naar je home!");
            } else {
                player.sendMessage(ChatColor.RED + "Je hebt geen home!");

            }
        }

        return true;
    }
    }


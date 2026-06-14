package Dev.Mats.eldoriaHomes.commands;

import Dev.Mats.eldoriaHomes.EldoriaHomes;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.checkerframework.checker.nullness.qual.NonNull;

public class DeleteHomeCommand implements CommandExecutor {

    private final EldoriaHomes plugin;

    public DeleteHomeCommand(EldoriaHomes plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NonNull CommandSender sender,
                             @NonNull Command command,
                             @NonNull String label,
                             String @NonNull [] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage(ChatColor.RED + "Alleen spelers kunnen dit commando gebruiken.");
            return true;
        }

        FileConfiguration config = plugin.getConfig();
        String uuid = player.getUniqueId().toString();

        if (config.contains(uuid)) {
            config.set(uuid, null);
            plugin.saveConfig();

            player.sendMessage(ChatColor.RED + "Je home is verwijderd!");
        } else {
            player.sendMessage(ChatColor.GOLD + "Je hebt geen home!");
        }

        return true;
    }
}
package Dev.Mats.eldoriaHomes.commands;

import Dev.Mats.eldoriaHomes.EldoriaHomes;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class SetHomeCommand  implements CommandExecutor {

    private EldoriaHomes plugin;

    public SetHomeCommand(EldoriaHomes plugin) {
        this.plugin = plugin;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

    if(sender instanceof Player){
        Player player = (Player) sender;
        FileConfiguration config = plugin.getConfig();
        String uuid = player.getUniqueId().toString();
        Location location = player.getLocation();

        config.set(uuid, location);
        plugin.saveConfig();
        player.sendMessage(ChatColor.GREEN + "Home succesvol gezet!");
    }







        return true;
    }
}

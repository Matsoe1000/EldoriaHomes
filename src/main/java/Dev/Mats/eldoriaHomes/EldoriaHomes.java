package Dev.Mats.eldoriaHomes;

import Dev.Mats.eldoriaHomes.commands.DeleteHomeCommand;
import Dev.Mats.eldoriaHomes.commands.HomeCommand;
import Dev.Mats.eldoriaHomes.commands.SetHomeCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class EldoriaHomes extends JavaPlugin {

    @Override
    public void onEnable() {

        getCommand("sethome").setExecutor(new SetHomeCommand(this));
        getCommand("home").setExecutor(new HomeCommand(this));
        getCommand("deletehome").setExecutor(new DeleteHomeCommand(this));

    getConfig().options().copyDefaults(true);
    saveConfig();

    }

    @Override
    public void onDisable() {

        super.onDisable();
    }
}

package net.tutla.donate;

import net.tutla.donate.command.DonateCommand;
import net.tutla.donate.command.SetDonateCommand;
import net.tutla.donate.command.SetDonateMessageCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class Donate extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getCommand("donate").setExecutor(new DonateCommand(this));
        getCommand("setdonate").setExecutor(new SetDonateCommand(this));
        getCommand("setdonatemessage").setExecutor(new SetDonateMessageCommand(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

package net.tutla.donate.command;

import net.tutla.donate.Donate;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class SetDonateCommand implements CommandExecutor {

    private final Donate plugin;

    public SetDonateCommand(Donate plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {

        if (args.length == 0) return false;

        String link = args[0];

        plugin.getConfig().set("donate-link", link);
        plugin.saveConfig();

        sender.sendMessage("Donate link updated.");
        return true;
    }
}

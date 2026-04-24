package net.tutla.donate.command;

import net.tutla.donate.Donate;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class SetDonateMessageCommand implements CommandExecutor {

    private final Donate plugin;

    public SetDonateMessageCommand(Donate plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (args.length == 0) return false;

        String message = String.join(" ", args);

        plugin.getConfig().set("donate-message", message);
        plugin.saveConfig();

        sender.sendMessage("Donate message updated.");
        return true;
    }
}

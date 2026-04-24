package net.tutla.donate.command;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.tutla.donate.Donate;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class DonateCommand implements CommandExecutor {

    private final Donate plugin;
    private final MiniMessage mm = MiniMessage.miniMessage();

    public DonateCommand(Donate plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {

        String link = plugin.getConfig().getString("donate-link");
        String message = plugin.getConfig().getString("donate-message");

        if (link == null || message == null) {
            sender.sendMessage("Donate not configured.");
            return true;
        }

        message = message+"\nClick here: <click:open_url:'"+link+"'><green>Donate</green></click>";

        Component component = mm.deserialize(message);
        sender.sendMessage(component);

        return true;
    }
}

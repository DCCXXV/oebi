package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class HelpCommand implements Command {

    private final CommandRegistry commandRegistry;

    // temp fix probably
    @Lazy
    public HelpCommand(CommandRegistry commandRegistry) {this.commandRegistry = commandRegistry;}

    @Override
    public String name() {
        return "help";
    }

    @Override
    public void execute(Player sender, String args) {
        sender.sendSystem("List of every command:");
        for (Command c : commandRegistry.listCommands()) {
            sender.send("\t" + c.name());
        }
    }
}

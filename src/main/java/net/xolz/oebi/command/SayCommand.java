package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.World;
import org.springframework.stereotype.Component;

@Component
public class SayCommand implements Command {

    private final World world;

    public SayCommand(World world) {
        this.world = world;
    }

    @Override
    public String name() {
        return "say";
    }

    @Override
    public void execute(Player sender, String args) {
        if (args.isBlank()) {
            sender.sendSystem("Type your message after \"say\".");
            return;
        }

        for (Player p : world.getPlayers()) {
            if (p == sender) {
                p.send("[#" + sender.getNumber() + "] " + "Me: " + args);
            } else {
                p.send("[#" + sender.getNumber() + "] " + sender.getDescription() + ": " + args);
            }
        }
    }
}

package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.World;
import org.springframework.stereotype.Component;

@Component
public class WhoCommand implements Command {

    private final World world;

    public WhoCommand(World world) {
        this.world = world;
    }

    @Override
    public String name() {
        return "who";
    }

    @Override
    public void execute(Player sender, String args) {
        for (Player p : world.getPlayers()) {
            if (p == sender) {
                sender.send("[#" + p.getNumber() + "] " + p.getDescription() + " (Me).");
            } else {
                sender.send("[#" + p.getNumber() + "] " + p.getDescription() + ".");
            }
        }
    }
}

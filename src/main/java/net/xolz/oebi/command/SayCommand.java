package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import org.springframework.stereotype.Component;

@Component
public class SayCommand implements Command {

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

        for (Player p : sender.getRoom().listOccupants()) {
            if (p == sender) {
                p.send("[#" + sender.getNumber() + "] " + "Me: " + args);
            } else {
                p.send("[#" + sender.getNumber() + "] " + sender.getDescription() + ": " + args);
            }
        }
    }
}

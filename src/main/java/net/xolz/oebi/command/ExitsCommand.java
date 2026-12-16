package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.room.Exit;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExitsCommand implements Command {

    @Override
    public String name() {
        return "exits";
    }

    @Override
    public void execute(Player sender, String args) {
        List<Exit> exits = sender.getRoom().listExits().values().stream()
                .filter(exit -> !exit.isHidden())
                .toList();
        if (exits.isEmpty()) {
            sender.send("I cannot see any exits.");
        } else if (exits.size() == 1) {
            sender.send("I can see one possible exit:");
            sender.send("\t" + exits.getFirst().name());
        } else {
            sender.send("I can see a few possible exits:");
            for (Exit exit : exits) {
                sender.send("\t" + exit.name());
            }
        }
    }
}

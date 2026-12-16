package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import org.springframework.stereotype.Component;

@Component
public class LookCommand implements Command {

    @Override
    public String name() {
        return "look";
    }

    @Override
    public void execute(Player sender, String args) {
        sender.send(sender.getRoom().describeTo(sender));
    }
}

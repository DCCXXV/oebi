package net.xolz.oebi.command;

import net.xolz.oebi.domain.World;
import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.room.Exit;
import org.springframework.stereotype.Component;

@Component
public class GoCommand implements Command {

    private final World world;

    public GoCommand(World world) {
        this.world = world;
    }

    @Override
    public String name() {
        return "go";
    }

    @Override
    public void execute(Player sender, String args) {
        Exit exit = sender.getRoom().findExit(args).orElse(null);
        if (exit != null) {
            world.move(sender, exit);
        } else {
            sender.sendSystem(args + " is not an exit.");
        }
    }
}

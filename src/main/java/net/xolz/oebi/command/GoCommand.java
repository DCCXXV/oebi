package net.xolz.oebi.command;

import net.xolz.oebi.domain.World;
import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.room.Exit;
import net.xolz.oebi.domain.room.Room;
import org.springframework.stereotype.Component;

import java.util.Map;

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
        Room room = sender.getRoom();
        Map<String, Exit> exits = room.listExits();
        Exit exit = exits.get(args);
        if (exit != null) {
            world.move(sender, exit);
        } else {
            sender.sendSystem(args + " is not an exit.");
        }
    }
}

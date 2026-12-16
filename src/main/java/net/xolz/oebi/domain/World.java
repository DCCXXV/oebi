package net.xolz.oebi.domain;

import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.room.EntryResult;
import net.xolz.oebi.domain.room.Exit;
import net.xolz.oebi.domain.room.Passage;
import net.xolz.oebi.domain.room.Room;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class World {

    private final Map<Long, Player> players = new ConcurrentHashMap<>();
    private final Room startingRoom;

    public World() {
        Room statue = new Room("The Statue", "A square room with a very tall ceiling, an 8 meters statue stands in the middle.");
        Room boring = new Room("Nothing", "A small room with white walls.");
        connect(statue, "narrow door", boring, "narrow door");
        this.startingRoom = statue;
    }

    public Room getStartingRoom() {
        return startingRoom;
    }

    public void addPlayer(Player player) {
        players.put(player.getNumber(), player);
        player.getRoom().addOccupant(player);
    }

    public void removePlayer(Player player) {
        players.remove(player.getNumber());
        player.getRoom().removeOccupant(player);
    }

    public Collection<Player> getPlayers() {
        return Collections.unmodifiableCollection(players.values());
    }

    public Optional<Player> findPlayer(long number) {
        return Optional.ofNullable(players.get(number));
    }

    public Passage connect(Room roomA, String nameA, Room roomB, String nameB) {
        Passage passage = new Passage(roomA, nameA, roomB, nameB);
        roomA.addExit(passage.sideA());
        roomB.addExit(passage.sideB());
        return passage;
    }

    public void move(Player player, Exit exit) {
        EntryResult usable = exit.canUse(player);
        if (!usable.allowed()) {
            player.send(usable.reason());
            return;
        }

        Room origin = player.getRoom();
        Room destination = exit.destination(player);
        EntryResult enterable = destination.canEnter(player);
        if (!enterable.allowed()) {
            player.send(enterable.reason());
            return;
        }

        Exit entrance = exit.counterpart().orElse(exit);

        origin.removeOccupant(player);
        origin.notifyOccupants(render(exit.texts().leave(), player, exit), player);
        player.setRoom(destination);
        destination.addOccupant(player);
        destination.notifyOccupants(render(entrance.texts().arrive(), player, entrance), player);
        player.send(render(exit.texts().self(), player, exit));
        player.send(destination.describeTo(player));
    }

    private static String render(String template, Player player, Exit exit) {
        String text = template
                .replace("{who}", player.getDescription().toLowerCase())
                .replace("{exit}", exit.name());
        return text.isEmpty() ? text : Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}

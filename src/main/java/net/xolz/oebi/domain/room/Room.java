package net.xolz.oebi.domain.room;

import jakarta.annotation.Nullable;
import net.xolz.oebi.domain.player.Player;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Room {
    private final String name;
    private final String desc;

    private final Map<String, Exit> exits = new ConcurrentHashMap<>();
    private final List<EntryRule> entryRules = new CopyOnWriteArrayList<>();

    private final Set<Player> occupants = ConcurrentHashMap.newKeySet();

    public Room(String name, String desc) {
        this.name = name;
        this.desc = desc;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public String describeTo(Player viewer) {
        StringBuilder text = new StringBuilder(desc);
        for (Player o : occupants) {
            if (o != viewer) text.append("\n").append(o.getDescription()).append(" is here.");
        }
        return text.toString();
    }

    public void addExit(Exit exit) {
        exits.put(exitKey(exit.name()), exit);
    }

    public void removeExit(String exitName) {
        exits.remove(exitKey(exitName));
    }

    public Optional<Exit> findExit(String exitName) {
        return Optional.ofNullable(exits.get(exitKey(exitName)));
    }

    private static String exitKey(String exitName) {
        return exitName.toLowerCase(Locale.ROOT);
    }

    public Map<String, Exit> listExits() {
        return Map.copyOf(exits);
    }

    public void addRule(EntryRule rule) {
        entryRules.add(rule);
    }

    public void removeRule(EntryRule rule) {
        entryRules.remove(rule);
    }

    public EntryResult canEnter(Player player) {
        for (EntryRule r : entryRules) {
            EntryResult result = r.check(player, this);
            if (!result.allowed()) return result;
        }

        return EntryResult.allow();
    }

    public void addOccupant(Player occupant) {
        occupants.add(occupant);
    }

    public void removeOccupant(Player occupant) {
        occupants.remove(occupant);
    }

    public Collection<Player> listOccupants() {
        return Collections.unmodifiableCollection(occupants);
    }

    public void notifyOccupants(String text, @Nullable Player sender) {
        for (Player o : occupants) {
            if (o != sender) o.send(text);
        }
    }
}

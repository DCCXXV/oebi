package net.xolz.oebi.domain;

import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class World {
    private final Map<Long, Player> players = new ConcurrentHashMap<>();

    public void addPlayer(Player player) {
        players.put(player.getNumber(), player);
    }

    public void removePlayer(Player player) {
        players.remove(player.getNumber());
    }

    public Collection<Player> getPlayers() {
        return Collections.unmodifiableCollection(players.values());
    }

    public Optional<Player> findPlayer(long number) {
        return Optional.ofNullable(players.get(number));
    }
}

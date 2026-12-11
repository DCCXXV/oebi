package net.xolz.oebi.domain.room;

import net.xolz.oebi.domain.player.Player;

import java.util.Optional;

public interface Exit {
    String name();

    ExitTexts texts();

    Room destination(Player player);

    default EntryResult canUse(Player player) {
        return EntryResult.allow();
    }

    default boolean isHidden() {
        return false;
    }

    default Optional<Exit> counterpart() {
        return Optional.empty();
    }
}

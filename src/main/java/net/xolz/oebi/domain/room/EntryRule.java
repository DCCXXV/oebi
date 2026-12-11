package net.xolz.oebi.domain.room;

import net.xolz.oebi.domain.player.Player;

@FunctionalInterface
public interface EntryRule {
    EntryResult check(Player player, Room room);
}

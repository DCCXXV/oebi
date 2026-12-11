package net.xolz.oebi.domain.room;

import net.xolz.oebi.domain.player.Player;

@FunctionalInterface
public interface ExitRule {
    EntryResult check(Player player, Exit exit);
}

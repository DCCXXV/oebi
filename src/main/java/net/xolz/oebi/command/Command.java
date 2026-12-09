package net.xolz.oebi.command;

import net.xolz.oebi.domain.Player;

public interface Command {
    String name();
    void execute(Player sender, String args);
}

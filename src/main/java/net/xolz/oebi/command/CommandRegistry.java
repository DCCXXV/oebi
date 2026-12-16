package net.xolz.oebi.command;

import net.xolz.oebi.domain.player.Player;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class CommandRegistry {
    private final Map<String, Command> commands;

    public CommandRegistry(List<Command> commandList) {
        this.commands = commandList.stream().collect(Collectors.toMap(Command::name, Function.identity()));
    }

    public void dispatch(Player player, String input) {
        String line = input.replaceAll("[\\p{Cc}\\p{Zl}\\p{Zp}]+", " ").strip();
        if (line.isEmpty()) return;

        String[] splitInput = line.split("\\s+", 2);
        String commandName = splitInput[0].toLowerCase(Locale.ROOT);
        String args = (splitInput.length > 1) ? splitInput[1] : "";

        Command c = commands.get(commandName);
        if (c != null) {
            c.execute(player, args);
        } else {
            player.send("I cannot do that");
        }
    }

    public List<Command> listCommands() {
        return commands.values().stream().toList();
    }
}

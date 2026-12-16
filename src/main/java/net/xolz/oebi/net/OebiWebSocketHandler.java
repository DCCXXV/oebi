package net.xolz.oebi.net;

import net.xolz.oebi.command.CommandRegistry;
import net.xolz.oebi.domain.player.Player;
import net.xolz.oebi.domain.player.PlayerNumberGenerator;
import net.xolz.oebi.domain.World;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class OebiWebSocketHandler extends TextWebSocketHandler {

    private final Map<WebSocketSession, Player> players = new ConcurrentHashMap<>();
    private final PlayerNumberGenerator png;
    private final World world;
    private final CommandRegistry commandRegistry;

    public OebiWebSocketHandler(World world, PlayerNumberGenerator numberGenerator, CommandRegistry commandRegistry) {
        this.png = numberGenerator;
        this.world = world;
        this.commandRegistry = commandRegistry;
    }

    @Override
    public void afterConnectionEstablished(@NonNull WebSocketSession session) throws Exception {
        Player newPlayer = new Player(new WebSocketConnectionAdapter(session), png.next(), world.getStartingRoom());
        players.put(session, newPlayer);
        world.addPlayer(newPlayer);
        newPlayer.send("Welcome to [oebi] !");
        newPlayer.send(newPlayer.getRoom().describeTo(newPlayer));
    }

    @Override
    public void afterConnectionClosed(@NonNull WebSocketSession session, @NonNull CloseStatus status) throws Exception {
        Player removedPlayer = players.remove(session);

        if (removedPlayer != null)
            world.removePlayer(removedPlayer);
    }

    @Override
    protected void handleTextMessage(@NonNull WebSocketSession session, TextMessage message) throws Exception {
        commandRegistry.dispatch(players.get(session), message.getPayload());
    }
}

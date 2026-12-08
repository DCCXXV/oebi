package net.xolz.oebi.net;

import net.xolz.oebi.game.Player;
import net.xolz.oebi.game.PlayerNumberGenerator;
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

    public OebiWebSocketHandler(PlayerNumberGenerator numberGenerator) {
        this.png = numberGenerator;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Player newPlayer = new Player(new WebSocketConnectionAdapter(session), png.next());
        players.put(session, newPlayer);
        newPlayer.send("Welcome to [ oebi ] !");
    }

    @Override
    public void afterConnectionClosed(@NonNull WebSocketSession session, @NonNull CloseStatus status) throws Exception {
        players.remove(session);
    }

    @Override
    protected void handleTextMessage(@NonNull WebSocketSession session, TextMessage message) throws Exception {
        String text = message.getPayload();
        Player sender = players.get(session);
        for (Player p : players.values()) {
            if (p == sender) {
                p.send("[#" + sender.getNumber() + "] " + "You: " + text);
            } else {
                p.send("[#" + sender.getNumber() + "] " + sender.getDescription() + ": " + text);
            }
        }
    }
}

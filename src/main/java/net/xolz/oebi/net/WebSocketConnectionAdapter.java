package net.xolz.oebi.net;

import net.xolz.oebi.domain.player.Connection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;

public class WebSocketConnectionAdapter implements Connection {

    private static final Logger log = LoggerFactory.getLogger(WebSocketConnectionAdapter.class);
    private final WebSocketSession wss;

    WebSocketConnectionAdapter(WebSocketSession session) {
        this.wss = session;
    }

    @Override
    public void send(String text) {
        TextMessage textmsg = new TextMessage(text);
        try {
            wss.sendMessage(textmsg);
        } catch (IOException e) {
            log.error("Failed to send message to session {}", wss.getId(), e);
        }
    }
}

package net.xolz.oebi.net;

import net.xolz.oebi.domain.player.Connection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.ConcurrentWebSocketSessionDecorator;

import java.io.IOException;

public class WebSocketConnectionAdapter implements Connection {

    private static final Logger log = LoggerFactory.getLogger(WebSocketConnectionAdapter.class);
    private static final int SEND_TIME_LIMIT_MS = 5_000;
    private static final int BUFFER_SIZE_LIMIT_BYTES = 64 * 1024;

    private final WebSocketSession wss;

    WebSocketConnectionAdapter(WebSocketSession session) {
        this.wss = new ConcurrentWebSocketSessionDecorator(session, SEND_TIME_LIMIT_MS, BUFFER_SIZE_LIMIT_BYTES);
    }

    @Override
    public void send(String text) {
        TextMessage textmsg = new TextMessage(text);
        try {
            wss.sendMessage(textmsg);
        } catch (IOException | RuntimeException e) {
            log.warn("Failed to send message to session {}, closing it", wss.getId(), e);
            close();
        }
    }

    private void close() {
        try {
            wss.close(CloseStatus.SESSION_NOT_RELIABLE);
        } catch (IOException | RuntimeException e) {
            log.debug("Failed to close session {}", wss.getId(), e);
        }
    }
}

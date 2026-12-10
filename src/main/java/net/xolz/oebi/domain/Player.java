package net.xolz.oebi.domain;

public class Player {

    private final Connection conn;
    private String description;
    private final long number;

    public Player(Connection session, long number) {
        this.conn = session;
        this.number = number;
        this.description = generateDescription();
    }

    private String generateDescription() {
        return "A human figure";
    }

    public void send(String text) {
        conn.send(text);
    }

    public void sendSystem(String text) {
        conn.send("[oebi]: " + text);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getNumber() {
        return number;
    }
}

package net.xolz.oebi.domain.player;

import net.xolz.oebi.domain.room.Room;

public class Player {

    private final Connection conn;
    private String description;
    private final long number;

    private Room currentRoom;

    public Player(Connection session, long number, Room room) {
        this.conn = session;
        this.number = number;
        this.description = generateDescription();
        this.currentRoom = room;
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

    public Room getRoom() {
        return currentRoom;
    }

    public void setRoom(Room room) {
        this.currentRoom = room;
    }
}

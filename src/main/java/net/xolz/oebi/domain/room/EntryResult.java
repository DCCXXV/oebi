package net.xolz.oebi.domain.room;

public record EntryResult(boolean allowed, String reason) {

    public static EntryResult allow() {
        return new EntryResult(true, "");
    }

    /**
     * @param reason write in first person
     */
    public static EntryResult deny(String reason) {
        return new EntryResult(false, reason);
    }
}

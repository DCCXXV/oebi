package net.xolz.oebi.domain.room;

import net.xolz.oebi.domain.player.Player;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Passage {
    public final class Side implements Exit {

        private final Room room;
        private final String name;
        private final List<ExitRule> rules = new CopyOnWriteArrayList<>();
        private volatile ExitTexts texts = ExitTexts.defaults();
        private volatile boolean hidden = false;

        private Side(Room room, String name) {
            this.room = room;
            this.name = name;
        }

        public Passage passage() {
            return Passage.this;
        }

        public Room room() {
            return room;
        }

        public Side other() {
            return this == a ? b : a;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public ExitTexts texts() {
            return texts;
        }

        public void setTexts(ExitTexts texts) {
            this.texts = texts;
        }

        @Override
        public Room destination(Player player) {
            return other().room;
        }

        @Override
        public EntryResult canUse(Player player) {
            for (ExitRule r : rules) {
                EntryResult result = r.check(player, this);
                if (!result.allowed()) return result;
            }
            return EntryResult.allow();
        }

        public void addRule(ExitRule rule) {
            rules.add(rule);
        }

        public void removeRule(ExitRule rule) {
            rules.remove(rule);
        }

        @Override
        public boolean isHidden() {
            return hidden;
        }

        public void setHidden(boolean hidden) {
            this.hidden = hidden;
        }

        @Override
        public Optional<Exit> counterpart() {
            return Optional.of(other());
        }
    }

    private final Side a;
    private final Side b;

    public Passage(Room roomA, String nameA, Room roomB, String nameB) {
        this.a = new Side(roomA, nameA);
        this.b = new Side(roomB, nameB);
    }

    public Side sideA() {
        return a;
    }

    public Side sideB() {
        return b;
    }

    public Optional<Side> sideIn(Room room) {
        if (a.room == room) return Optional.of(a);
        if (b.room == room) return Optional.of(b);
        return Optional.empty();
    }
}

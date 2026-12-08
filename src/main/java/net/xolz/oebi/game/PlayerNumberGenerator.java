package net.xolz.oebi.game;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class PlayerNumberGenerator {
    private final AtomicLong number;

    public PlayerNumberGenerator() {
        this.number = new AtomicLong(0);
    }

    public long next() {
        return number.incrementAndGet();
    }
}

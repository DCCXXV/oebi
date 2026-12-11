package net.xolz.oebi.domain.player;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

// TODO: interface with this in memory impl for dev + db impl for prod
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

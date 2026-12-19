package com.stardevllc.clock.condition;

import com.stardevllc.clock.Clock;
import com.stardevllc.clock.snapshot.ClockSnapshot;

/**
 * See {@link Clock#setEndCondition(ClockEndCondition)}
 * @param <T> The snapshot type
 */
@FunctionalInterface
public interface ClockEndCondition<T extends ClockSnapshot> {
    
    /**
     * Returns if the clock should end
     * @param snapshot The clock snapshot
     * @return true if the clock should end or false if it should keep going
     */
    boolean shouldEnd(T snapshot);
}

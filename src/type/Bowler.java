package type;

import Stats.BattingStats;
import Stats.BowlingStats;

public interface Bowler extends BowlingStats {
    int bowlBall();
    String getName();
}

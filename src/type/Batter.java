package type;

import Stats.BattingStats;
import Stats.BowlingStats;

public interface Batter extends BattingStats {
    int playShot();
    String getName();
}

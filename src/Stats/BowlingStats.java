package Stats;

public interface BowlingStats {
    int getNoOverBowled();
    void incOverBowled();

    int getRunGiven();
    void addRunGiven(int run);

    int getWicket();
    void incWicket();
}



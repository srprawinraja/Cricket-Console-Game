package Stats;

public interface BattingStats {
    int getRunsScored();
    void addRunsScored(int run);

    int getBalls();
    void incBalls();

    int getNoOfFour();
    void incNoOfFour();

    int getNoOfSix();
    void incNoOfSix();
}



package model;

public class Match {
    private Team teamA;
    private Team teamB;
    private Innings firstInnings;
    private Innings secondInnings;

    public  Match(Team teamA, Team teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
    }

    public Team getTeamB() {
        return teamB;
    }

    public Team getTeamA() {
        return teamA;
    }
    public void setUpInnings(Innings firstInnings, Innings secondInnings) {
        this.firstInnings = firstInnings;
        this.secondInnings = secondInnings;
    }

    public int toss(){
        double random = Math.random();
        if(random<=0.5){
            return -1;
        }
        return 1;
    }


    public Innings getSecondInnings() {
        return secondInnings;
    }

    public Innings getFirstInnings() {
        return firstInnings;
    }



}

package model;

import type.Batter;
import type.Bowler;

public class Ball {
    private int ballNumber;
    private Batter batsman;
    private Bowler bowler;
    private int runs;


    private int extraRuns;
    private boolean isWicket;
    private boolean isExtra;
    private String extraType;

    public Ball(int ballNumber, Batter batsman, Bowler bowler, int runs, boolean isWicket, String extraType, boolean isExtra, int extraRuns) {
        this.ballNumber = ballNumber;
        this.batsman = batsman;
        this.bowler = bowler;
        this.runs = runs;
        this.isWicket = isWicket;
        this.extraType = extraType;
        this.isExtra = isExtra;
        this.extraRuns = extraRuns;
    }

    public int getBallNumber() {
        return ballNumber;
    }

    public void setBallNumber(int ballNumber) {
        this.ballNumber = ballNumber;
    }

    public Batter getBatsman() {
        return batsman;
    }

    public void setBatsman(Batter batsman) {
        this.batsman = batsman;
    }

    public Bowler getBowler() {
        return bowler;
    }

    public void setBowler(Bowler bowler) {
        this.bowler = bowler;
    }

    public int getRun() {
        return runs;
    }
    public int getTotalRuns() {
        return runs + extraRuns;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public int getExtraRuns() {
        return extraRuns;
    }

    public void setExtraRuns(int extraRuns) {
        this.extraRuns = extraRuns;
    }

    public boolean isWicket() {
        return isWicket;
    }

    public void setWicket(boolean wicket) {
        isWicket = wicket;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    public String getExtraType() {
        return extraType;
    }

    public void setExtraType(String extraType) {
        this.extraType = extraType;
    }

}

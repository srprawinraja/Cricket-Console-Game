package model;

import Stats.BattingStats;
import Stats.BowlingStats;
import type.Batter;
import type.Bowler;

import java.util.Random;

public class Player implements Batter, Bowler {
    private static int totalCount=0;
    private int id;
    private String name;
    private Random rand;
    private int runScored;
    private int runGiven;
    private int ball;
    private int noOfFour;
    private int noOfSix;
    private int noOverBowled;
    private int run;
    private int wicket;

    public Player(String name) {
        this.id = totalCount++;
        this.name = name;
        this.rand = new Random();
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public int getTotalCount(){
        return totalCount;
    }

    @Override
    public int playShot() {
        int r = rand.nextInt(11); // total weight = 11

        if (r < 1) return 0;      // 1
        if (r < 5) return 1;      // 4 (most likely)
        if (r < 7) return 2;      // 2
        if (r < 9) return 3;      // 2
        if (r < 10) return 4;     // 1
        return 6;                 // 1
    }

    @Override
    public int bowlBall() {

        int num = rand.nextInt(100);

        // 8% Wicket (Bowler responsible)
        if (num < 8) {
            return -3; // Wicket (Bowler)
        }

        // 70% Normal Ball
        else if (num < 80) {
            return 0; // Normal ball
        }

        // 10% Wide
        else if (num < 90) {
            return -1; // Wide
        }

        // 10% No Ball
        else {
            return -2; // No Ball
        }
    }

    @Override
    public int getNoOverBowled() {
        return noOverBowled;
    }

    @Override
    public void incOverBowled() {
        noOverBowled++;
    }

    @Override
    public int getRunGiven() {
        return runGiven;
    }


    @Override
    public int getRunsScored() {
        return run;
    }




    @Override
    public void addRunGiven(int run) {
        runGiven+=run;
    }

    @Override
    public void addRunsScored(int run) {
        this.run+=run;
    }

    @Override
    public int getWicket() {
        return wicket;
    }

    @Override
    public void incWicket() {
        wicket++;
    }

    @Override
    public int getBalls() {
        return ball;
    }

    @Override
    public void incBalls() {
        ball++;
    }

    @Override
    public int getNoOfFour() {
        return noOfFour;
    }

    @Override
    public void incNoOfFour() {
        noOfFour++;
    }

    @Override
    public int getNoOfSix() {
        return noOfSix;
    }

    @Override
    public void incNoOfSix() {
        noOfSix++;
    }
}

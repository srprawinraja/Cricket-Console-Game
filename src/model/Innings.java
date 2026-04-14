package model;

import type.Batter;
import type.Bowler;
import view.InningsView;

import java.util.ArrayList;
import java.util.List;

import static util.PrintUtil.print;
import static util.PrintUtil.printHeading;

public class Innings {


    private int totalOver;



    private Team battingTeam;
    private Team bowlingTeam;

    private int totalWicket;

    private int currentWicket;
    private int currentBall=0;
    private List<List<Ball>> overBalls;
    private List<Player> yetToBat;
    private List<Player> gotOutPlayers;
    private List<Player> bowledPlayers;
    private List<Player> bowlers;



    private Batter striker;
    private Batter nonStriker;
    private Bowler currentBowler;

    public Innings(Team battingTeamA, Team bowlingTeam, int totalOver) {
        this.battingTeam = battingTeamA;
        this.bowlingTeam = bowlingTeam;
        this.totalOver = totalOver;
        totalWicket = 11;
        currentWicket = 1;
        overBalls = new ArrayList<>(totalOver);
        for(int i=0;i<totalOver;i++){
            overBalls.add(new ArrayList<>());
        }
        yetToBat = new ArrayList<>();
        gotOutPlayers = new ArrayList<>();
        bowlers = new ArrayList<>();
        bowledPlayers = new ArrayList<>();
        fillBatters(battingTeam);
        fillBowlers(bowlingTeam);
    }
    public void setStriker(){
        this.striker = striker;
    }
    public Batter getStriker(){
        return  striker;
    }
    public void setNonStriker(){
        this.nonStriker = nonStriker;
    }
    public Batter getNonStriker(){
        return nonStriker;
    }
    public boolean isStrikerThere(){
        return striker != null;
    }
    public boolean isNonStrikerThere(){
        return nonStriker != null;
    }
    public void addBall(int over, int run, boolean isWicket, String extraType, int extraRun, boolean isExtra){
        Ball ball = new Ball(overBalls.get(over-1).size()+1, striker, currentBowler, run, isWicket, extraType, isExtra, extraRun);
        overBalls.get(over-1).add(new Ball(overBalls.get(over-1).size()+1, striker, currentBowler, run, isWicket, extraType, isExtra, extraRun));
        fillStats(ball);
        // run, ball, noOfFour, noOfSix
        // over, run, wicket
    }

    public void fillStats(Ball ball){
        striker.addRunsScored(ball.getRun());
        currentBowler.addRunGiven(ball.getTotalRuns());
        if(ball.getRun()==4){
            striker.incNoOfFour();
        } else if(ball.getRun()==6){
            striker.incNoOfSix();
        } else {
            if(ball.getRun()%2!=0){
                swapStrikers();
            }
        }
        if(ball.isWicket()){
            currentBowler.incWicket();
        }
    }
    public void swapStrikers(){
        Batter temp = striker;
        striker = nonStriker;
        nonStriker = temp;
    }

    public void removeStriker(){
        striker = null;
    }

    public void setBowler(Player bowler){
        currentBowler = bowler;
        bowledPlayers.add(bowler);
    }
    public boolean isPlayerGotOut(Player batter){
        return !yetToBat.contains(batter);
    }

    public void addStriker(Player player){
        if(!isStrikerThere()){
            striker = player;
        } else {
            nonStriker = player;
        }
        yetToBat.remove(player);
        gotOutPlayers.add(player);
    }

    public int getLastOverScore(int over){
        int score=0;
        for(Ball ball : overBalls.get(over-1)){
            score+=ball.getTotalRuns();
        }
        return score;
    }
    public int getLastOverExtraScore(int over){
        int extraScore=0;
        for(Ball ball : overBalls.get(over-1)){
            extraScore+=ball.getExtraRuns();
        }
        return extraScore;
    }
    public int getLastOverTotalScore(int over){
        return getLastOverScore(over)+getLastOverExtraScore(over);
    }
    public int getLastTotalWicket(int over){
        int wickets=0;
        for(Ball ball : overBalls.get(over-1)){
            wickets+=(ball.isWicket()) ? 1 : 0;
        }
        return wickets;
    }

    public Bowler getCurrentBowler(){
        return currentBowler;
    }

    public List<Player> getYetToBatPlayers() {
        return yetToBat;
    }

    public List<Player> getBowlers() {
        return bowlers;
    }

    public Team getBattingTeam() {
        return battingTeam;
    }

    public Team getBowlingTeam() {
        return bowlingTeam;
    }


    public int getTotalOver() {
        return totalOver;
    }
    public int getTotalTeamScore(){
        int score=0;
        for(int i=0; i<overBalls.size(); i++){
            for (int j=0; j<overBalls.get(i).size(); j++){
                score+=overBalls.get(i).get(j).getTotalRuns();
            }
        }
        return score;
    }
    public void showFinalInningScoreCard(){
        printHeading("INNINGS RECORD: "+battingTeam.getName());
        printInningBattingScoreCard();
        print("TOTAL SCORE: "+getTotalTeamScore()+"/"+gotOutPlayers.size());
        printInningBowlingScoreCard();
    }
    public void printInningBattingScoreCard(){
        InningsView.printBatterHeader();
        for(Player player : gotOutPlayers){
            InningsView.printBatter(player.getName(), player.getRunsScored(),player.getBalls(), player.getNoOfFour(), player.getNoOfSix());
        }
        InningsView.printBatter(striker.getName()+" *", striker.getRunsScored(),striker.getBalls(), striker.getNoOfFour(), striker.getNoOfSix());
        InningsView.printBatter(nonStriker.getName()+ " *", nonStriker.getRunsScored(),nonStriker.getBalls(), nonStriker.getNoOfFour(), nonStriker.getNoOfSix());

    }
    public void printInningBowlingScoreCard(){
        InningsView.printBowlerHeader();
        for(Player player : bowledPlayers){
            InningsView.printBowler(player.getName(), player.getNoOverBowled(),player.getRunsScored(), player.getWicket());
        }
    }
    private void fillBatters(Team team){
         yetToBat.addAll(team.getPlayers());
    }
    private void fillBowlers(Team team){
        bowlers.addAll(team.getPlayers());
    }


    public boolean isAllOut() {
        return yetToBat.isEmpty();
    }
}

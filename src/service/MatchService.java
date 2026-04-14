package service;

import model.Innings;
import model.Match;
import model.Player;
import model.Team;
import util.ScannerUtil;
import view.InningsView;
import view.TeamView;

import java.util.ArrayList;
import java.util.List;

import static util.PrintUtil.*;

public class MatchService {
    private static MatchService matchService;
    private static List<Match> matchList;
    private MatchService(){
        matchList = new ArrayList<>();
    }
    public static MatchService getInstance(){
        if(matchService == null){
            matchService = new MatchService();
        }
        return matchService;
    }
    public void setupMatch() {
        int teamAId = askChallengerTeam();
        int teamBId = askOpponentTeam(teamAId);

        startMatch(teamAId,teamBId);
    }
    public int askChallengerTeam(){
        TeamView.listTeams("PLEASE SELECT A TEAM");
        print("please enter a team id");
        int teamAId = ScannerUtil.getIntInp();
        if(!TeamService.getInstance().getTeamStatus(teamAId)){
            print("Invalid team");
            setupMatch();
        }
        return teamAId;
    }

    public int askOpponentTeam(int teamAId){

        TeamView.listTeams("PLEASE SELECT AN OPPONENT TEAM");

        print("please enter the opponent team id");
        int teamBId = ScannerUtil.getIntInp();
        if(teamBId == teamAId){
            print("both can't be same team");
            askOpponentTeam(teamAId);
        }
        if(!TeamService.getInstance().getTeamStatus(teamBId)){
            print("Invalid team");
            setupMatch();
        }
        return teamBId;
    }


    public void startMatch(int teamAId, int teamBId){

        Team teamA = TeamService.getInstance().getTeam(teamAId);
        Team teamB = TeamService.getInstance().getTeam(teamBId);
        Match match = new Match(teamA, teamB);
        matchList.add(match);
        print("match begins "+teamA.getName()+" vs "+teamB.getName());
        print("enter the number of over");
        int over = ScannerUtil.getIntInp();
        if(match.toss()==-1){
            print("Referee flips the coin...");
            print(teamA.getName()+" won the toss");
            chooseBatOrBowl(over, match, teamA, teamB);
        } else {
            print(teamB.getName()+" won the toss");
            chooseBatOrBowl(over, match, teamB, teamA);
        }
        startInnings(match.getFirstInnings());
        printHeading("innings break | "+"target: "+match.getFirstInnings().getTotalTeamScore());
        printHeading("innings 2 begins "+match.getSecondInnings().getBattingTeam().getName()+" batting");
        startInnings(match.getSecondInnings(), match.getFirstInnings().getTotalTeamScore());
        showFinalScoreCard(match);
    }
    public void listAllMatch(){
        for(Match match : matchList){
            printHeading(match.getTeamA().getName()+" vs "+match.getTeamB().getName());
            showFinalScoreCard(match);
            printLine();
            printLine();
        }
    }
    public static void showFinalScoreCard(Match match){
        printHeading("final score card");
        match.getFirstInnings().showFinalInningScoreCard();
        match.getSecondInnings().showFinalInningScoreCard();
        printLine();
        if(match.getFirstInnings().getTotalTeamScore() < match.getSecondInnings().getTotalTeamScore()){
            printHeading(match.getSecondInnings().getBattingTeam().getName()+" won the match");
        } else {
            printHeading(match.getFirstInnings().getBattingTeam().getName()+" won the match");
        }
    }

    public void chooseBatOrBowl(int over, Match match, Team teamWonToss, Team teamLostToss){
        print("choose 1) bat or 2) bowl");
        int selected =  ScannerUtil.getIntInp();
        if(selected==1){
            match.setUpInnings(new Innings(teamWonToss, teamLostToss, over), new Innings(teamLostToss, teamWonToss, over));
        } else {
            match.setUpInnings(new Innings(teamLostToss, teamWonToss, over), new Innings(teamWonToss, teamLostToss, over));
        }

    }

    public void startInnings(Innings innings, int target){
        for(int over=1; over<=innings.getTotalOver() && !innings.isAllOut() && innings.getTotalTeamScore()<target; over++){
            addStrikers(innings);
            addCurrentBowler(innings);
            startOver(over, innings, target);
        }
    }
    public void startInnings(Innings innings){
        for(int over=1; over<=innings.getTotalOver() && !innings.isAllOut(); over++){
            addStrikers(innings);
            addCurrentBowler(innings);
            startOver(over, innings);
        }
    }
    //
    public void startOver(int over, Innings innings, int target) {

        int noOfBall = 0;
        while (noOfBall < 6 && !innings.isAllOut() && innings.getTotalTeamScore() <= target) {
            //            Ball 2.1 (Strike: Phil Salt) [Press Enter to bowl]
            printnl("Ball " + over + "." + (noOfBall + 1) + " (Strike: " + innings.getStriker().getName() + ") [Press Enter to bowl]");
            ScannerUtil.getStrInp();
            int ball = innings.getCurrentBowler().bowlBall();
            // -3 wicket, -4 runout, 0 normal ball -1 wide -2 no ball
            if (ball == -3) {
                innings.addBall(over, 0, true, "WICKET", 0, false);
                printHeading("WICKET");
                innings.getCurrentBowler().incOverBowled();
                print("out: " + innings.getStriker().getName() + " (" + innings.getStriker().getRunsScored() + " off " + innings.getStriker().getBalls() + ")");
                innings.removeStriker();
                addStrikers(innings);
                // wicket
            } else if (ball == 0) {
                int bat = innings.getStriker().playShot();
                innings.getCurrentBowler().incOverBowled();
                print("Result: " + bat + " runs");
                innings.addBall(over, bat, false, "NONE", 0, false);
                // normal ball
            } else if (ball == 1) {
                int bat = innings.getStriker().playShot();
                print("Result: " + bat + " runs");
                print("Extra WIDE");
                innings.addBall(over, bat, false, "WIDE", 1, true);
                noOfBall--;
                // wide
            } else {
                int bat = innings.getStriker().playShot();
                print("Result: " + bat + " runs");
                print("Extra NO BALL");
                innings.addBall(over, bat, false, "NO BALL", 0, false);
                noOfBall--;
                // no ball
            }
            noOfBall++;
        }
        printOverEnded(over);
        getOverScoreCard(over, innings, target);
        innings.swapStrikers();
    }

    public void startOver(int over, Innings innings){

        int noOfBall=0;
        while(noOfBall<6 && !innings.isAllOut()){
//            Ball 2.1 (Strike: Phil Salt) [Press Enter to bowl]
            printnl("Ball "+over+"."+(noOfBall+1) +" (Strike: "+innings.getStriker().getName()+") [Press Enter to bowl]");
            ScannerUtil.getStrInp();
            int ball = innings.getCurrentBowler().bowlBall();
            // -3 wicket, -4 runout, 0 normal ball -1 wide -2 no ball
            if(ball==-3){
                innings.getCurrentBowler().incOverBowled();
                innings.addBall(over,0, true, "WICKET", 0, false);
                printHeading("WICKET");
                print("out: "+innings.getStriker().getName()+" ("+innings.getStriker().getRunsScored()+" off "+innings.getStriker().getBalls()+")");
                innings.removeStriker();
                addStrikers(innings);
                // wicket
            } else if(ball==0){
                innings.getCurrentBowler().incOverBowled();
                int bat = innings.getStriker().playShot();
                print("Result: "+ bat+" runs");
                innings.addBall(over,bat, false, "NONE", 0, false);
                    // normal ball
            } else if(ball==1){
                int bat = innings.getStriker().playShot();
                print("Result: "+ bat+" runs");
                print("Extra WIDE");
                innings.addBall(over,bat, false, "WIDE", 1, true);
                noOfBall--;
                // wide
            } else {
                int bat = innings.getStriker().playShot();
                print("Result: "+ bat+" runs");
                print("Extra NO BALL");
                innings.addBall(over,bat, false, "NO BALL", 0, false);
                noOfBall--;
                // no ball
            }
            noOfBall++;
        }
        innings.getCurrentBowler().incOverBowled();
        printOverEnded(over);
        getOverScoreCard(over, innings);
        innings.swapStrikers();
    }
    public void addStrikers(Innings innings){
        String message = "PLEASE CHOOSE THE STRIKER";
        while(!innings.isStrikerThere() || !innings.isNonStrikerThere()) {
            InningsView.listBatters(innings, message);
            int battingPlayerId = ScannerUtil.getIntInp();
            if (!TeamService.getInstance().getPlayerStatus(innings.getBattingTeam().getId(), battingPlayerId)) {
                print("invalid player");
                addStrikers(innings);
                return;
            }
            Player batsman = TeamService.getInstance().getPlayer(innings.getBattingTeam().getId(), battingPlayerId);
            if(innings.isPlayerGotOut(batsman)){
                print("player is already got out, please choose again");
                addStrikers(innings);
                return;
            }
            innings.addStriker(TeamService.getInstance().getPlayer(innings.getBattingTeam().getId(), battingPlayerId));
            message = "please choose the non striker";
        }
    }


    public void addCurrentBowler(Innings innings){

        InningsView.listBowlers(innings, "please the choose the bowler");
        int bowlerPlayerId = ScannerUtil.getIntInp();
        if(!TeamService.getInstance().getPlayerStatus(innings.getBowlingTeam().getId(), bowlerPlayerId)){
            print("invalid player");
            addCurrentBowler(innings);
            return;
        }
        innings.setBowler(TeamService.getInstance().getPlayer(innings.getBowlingTeam().getId(), bowlerPlayerId));
    }
    public void getOverScoreCard(int over, Innings innings){
        print("Score: "+innings.getLastOverScore(over));
        print("Total Score: "+innings.getTotalTeamScore());
        print("Current Batters: "+innings.getStriker().getName()+"* ("+innings.getStriker().getRunsScored()+"), "+innings.getNonStriker().getName()+" ("+innings.getNonStriker().getRunsScored()+")");
    }
    public void getOverScoreCard(int over, Innings innings, int target){
        print("Score: "+innings.getLastOverScore(over));
        print("Current Batters: "+innings.getStriker().getName()+"* ("+innings.getStriker().getRunsScored()+"), "+innings.getNonStriker().getName()+" ("+innings.getNonStriker().getRunsScored()+")");
        print("Target: "+target+" | "+"Need "+(target-innings.getTotalTeamScore())+" runs in "+6*(innings.getTotalOver()-over)+" balls");
    }


}

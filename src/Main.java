import model.Innings;
import model.Match;
import model.Team;
import service.MatchService;
import service.TeamService;
import util.PrintUtil;
import util.ScannerUtil;
import view.TeamView;

import java.awt.*;
import java.util.Scanner;

import static util.PrintUtil.print;
import static util.PrintUtil.printHeading;

public class Main {
    public static void main(String[] args) {
        TeamService.getInstance().addDefaultTeam();
        intialMenu();
    }
    public static void intialMenu(){
        printHeading("CRICKET GAME");
        printHeading("SELECT AN OPTION");
        print("1. ADD TEAM");
        print("2. LIST TEAMS");
        print("3. LIST PLAYERS");
        print("4. START A MATCH");
        print("5. MATCH HISTORY");
        int selected = ScannerUtil.getIntInp();
        if(selected==1){
            addTeamMenu();

        } else if(selected==2){
            TeamView.listTeams("LIST OF TEAM");
        } else if(selected==3){
            TeamView.listPlayersMenu();
        } else if(selected==4){
            matchMenu();
        } else if(selected==5){
            MatchService.getInstance().listAllMatch();
        } else {
           print("invalid input");
        }
        intialMenu();
    }
    public static void matchMenu(){
        MatchService.getInstance().setupMatch();
    }

    public static void addTeamMenu(){
        TeamView.addTeamMenu();
    }
}
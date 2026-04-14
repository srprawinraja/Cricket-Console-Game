package view;

import model.Player;
import model.Team;
import service.TeamService;
import util.ScannerUtil;

import static util.PrintUtil.print;
import static util.PrintUtil.printHeading;

public class TeamView {
    private static TeamView teamView;

    public static void listTeams(String message){
        if(TeamService.getInstance().getTeams().isEmpty()){
            print("NO TEAM FOUND");
            return;
        }
        printHeading(message);
        for(Team team : TeamService.getInstance().getTeams()){
            print(team.getId()+" "+team.getName());
        }
    }
    public static void listPlayersMenu(){
        print("please enter the team id");
        int selected = ScannerUtil.getIntInp();
        TeamView.listPlayers(selected);
    }
    public static void addTeamMenu(){
        print("Enter team name");
        String name= ScannerUtil.getStrInp();
        int id = TeamService.getInstance().addTeam(name);
        print("please enter the 11 player name");
        int i=0;
        for(; i<11; i++){
            name=ScannerUtil.getStrInp();
            TeamService.getInstance().getTeam(id).addPlayer(name);
        }
        print("team added successfully");
    }
    public static void listPlayers(int id){
        if(TeamService.getInstance().getTeamStatus(id)) {
            int playerId=0;
            for (Player player : TeamService.getInstance().getTeam(id).getPlayers()) {
                print(playerId++ + " " + player.getName());
            }
        }
    }
    
}

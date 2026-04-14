package service;

import model.Player;
import model.Team;
import util.ScannerUtil;
import view.TeamView;

import java.util.ArrayList;
import java.util.List;

import static util.PrintUtil.print;

public class TeamService {
    private static TeamService teamService;
    private static List<Team> teams;
    private TeamService (){


    }

    public static TeamService getInstance(){
        if(teamService == null){
            teams = new ArrayList<>();
            teamService = new TeamService();
        }
        return teamService;
    }


    public void addDefaultTeam(){
        Team team1 = new Team("CSK");
        Team team2 = new Team("RCB");

        /* CSK Players */
        team1.addPlayer("Ruturaj Gaikwad");
        team1.addPlayer("Devon Conway");
        team1.addPlayer("Ajinkya Rahane");
        team1.addPlayer("Shivam Dube");
        team1.addPlayer("Moeen Ali");
        team1.addPlayer("Ravindra Jadeja");
        team1.addPlayer("MS Dhoni");
        team1.addPlayer("Deepak Chahar");
        team1.addPlayer("Maheesh Theekshana");
        team1.addPlayer("Tushar Deshpande");
        team1.addPlayer("Matheesha Pathirana");


        /* RCB Players */
        team2.addPlayer("Virat Kohli");
        team2.addPlayer("Faf du Plessis");
        team2.addPlayer("Rajat Patidar");
        team2.addPlayer("Glenn Maxwell");
        team2.addPlayer("Cameron Green");
        team2.addPlayer("Dinesh Karthik");
        team2.addPlayer("Mahipal Lomror");
        team2.addPlayer("Karn Sharma");
        team2.addPlayer("Mohammed Siraj");
        team2.addPlayer("Reece Topley");
        team2.addPlayer("Yash Dayal");
        teams.add(team1);
        teams.add(team2);
    }

    public int addTeam(String name){
        Team team = new Team(name);
        teams.add(team);
        return team.getId();
    }




    public List<Team> getTeams(){
        return teams;
    }


    public boolean getTeamStatus(int id){
        boolean status = false;
        for (Team team : teams){
            if(team.getId() == id){
                status = true;
            }
        }
        if(!status){
            print("Team Not Found");
        }
        return status;
    }
    public boolean getPlayerStatus(int teamId, int playerId){
        boolean status = false;
        for (Team team : teams){
            if(team.getId() == teamId){
                for(Player player : team.getPlayers()){
                    if(player.getId() == playerId){
                        status = true;
                        break;
                    }
                }
            }
        }
        return status;
    }
    public Player getPlayer(int teamId, int playerId){
        for (Team team : teams){
            if(team.getId() == teamId){
                for(Player player : team.getPlayers()){
                    if(player.getId() == playerId){
                        return player;
                    }
                }
            }
        }
        return null;
    }



    public Team getTeam(int id){
        return teams.get(id);
    }
}

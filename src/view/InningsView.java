package view;

import model.Innings;
import model.Player;

import static util.PrintUtil.*;

public class InningsView {


    public static void listBatters(Innings innings, String message){
        printHeading(message);
       for(Player batters : innings.getYetToBatPlayers()){
           print(batters.getId()+"  | "+batters.getName());

       }
    }
    public static void listBowlers(Innings innings, String message){
        printHeading(message);
        for(Player bowlers : innings.getBowlers()){
            print(bowlers.getId()+" "+bowlers.getName());
        }
    }

    public static void printBatterHeader() {

        printHeading("BATTERS");

        System.out.printf(
                "%-25s %5s %5s %5s %5s %8s\n",
                "BATTER", "R", "B", "4s", "6s", "SR"
        );

        System.out.println("--------------------------------------------------------------");
    }

    // Method to print batter details
    public static void printBatter(
            String name,
            int runs,
            int balls,
            int fours,
            int sixes) {

        System.out.printf(
                "%-25s %5d %5d %5d %5d\n",
                name,
                runs,
                balls,
                fours,
                sixes
        );
    }
    public static void printBowlerHeader() {

        printHeading("BOWLERS");

        System.out.printf(
                "%-25s %5s %5s %5s\n",
                "BOWLER", "O", "R", "W"
        );

        printLine();
    }

    // Method to print bowler details
    public static void printBowler(
            String name,
            double overs,
            int runs,
            int wickets) {

        System.out.printf(
                "%-25s %5.1f %5d %5d\n",
                name,
                overs,
                runs,
                wickets
        );
    }
}

package util;

public class PrintUtil {
    private PrintUtil printUtil;
    public static void print(String message){
        System.out.println(message.toUpperCase());
    }
    public static void printnl(String message){
        System.out.print(message.toUpperCase());
    }
    public static void print(){
        System.out.print("");
    }
    public static void printHeading(String heading){
        print("=======================================================================================================================");
        print(heading.toUpperCase());
        print("=======================================================================================================================");
    }
    public static void printOverEnded(int over){
        printHeading("---------- OVER "+ over +" COMPLETE ----------");
    }
    public static void printLine(){
        print("---------------------------------------------------");
    }
}

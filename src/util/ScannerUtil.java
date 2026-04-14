package util;

import java.util.Scanner;

public class ScannerUtil {
    private static final Scanner sc = new Scanner(System.in);
    public static int getIntInp(){
        int input = sc.nextInt();
        sc.nextLine();
        return input;
    }
    public static String getStrInp(){
        return sc.nextLine();
    }
}

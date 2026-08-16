package uz.pdp.util;

import java.util.Scanner;

public class Input {
      public static int number (String str ){
         System.out.println(str);
         Scanner scanner = new Scanner( System.in );
         return scanner.nextInt();
      }
      public static String str( String str){
          System.out.println(str);
         Scanner scanner = new Scanner ( System.in );
         return scanner.nextLine();
      }
    public static boolean test( String str){
        System.out.println(str);
        Scanner scanner = new Scanner ( System.in );
        return scanner.nextBoolean();
    }
}

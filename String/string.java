import java.util.*;

public class string {
 public static void main(String[] args) {
      //taking name as the input
    //   Scanner sc = new Scanner(System.in);
    //   System.out.print("Write your name :");
    //   String name = sc.next();
    //   System.out.print(name);
   

    //This is for the Concatination

    String fristname="Rohan";
    String lastName="Jantre";
    String full = fristname+" "+lastName;
    System.out.println(full.length());

    //CharAr
    for(int i=0;i<full.length();i++){
        System.out.println(full.charAt(i));
    }
 }
}


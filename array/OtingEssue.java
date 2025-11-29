import java.util.*;
public class OtingEssue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write Your Age:");
        int age =  sc.nextInt();

        if(age>18){
            System.out.print("Your Eliglbel for oting");
        }
        else{
            System.out.print("Your Not Eligible for oting");
        }
    }
}

import java.util.*;
public class Question {
    public static void main(String[] args) {
     int[] Numbers ={1,2,3,4,5,6,7,7,8};
     Scanner sc= new Scanner(System.in);
     System.out.print("Which Number You Need to find:");
     int a = sc.nextInt();
     for(int i=0;i<Numbers.length;i++){
       
        if(a==Numbers[i]){
        System.out.println("Yes You get Your Number in the array");
        }else{
            System.out.println("No number is find");
        }

     }


    }   
}


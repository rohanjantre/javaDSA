import java.text.NumberFormat.Style;
import java.util.*;
public class loop {
    //this is the looping in the java 
    public static void main(String[] args) {
    //  for(int i=1;i<=4;i++){
    //      for(int j=1;j<=4;j++){
    //         int c= i+j;
    //         if(c==5||c==2||i==j||c==8){
    //             System.out.print("#");
    //         }
            
    //         else{
    //             System.out.print(" ");
    //         }
           
    //      }
    //        System.out.println("");
    //  }   


    // this is same for the while loop
    //  int i =  0;
     
    //  while(i<4){
    //     int j =  0;
    //      while(j<4){
    //         System.out.print(" # ");
    //         j++;
    //      }
    //      System.out.println();
    //      i++;
    //  }



// this is for the do while statement

    // int i = 0;
    // do{
    //     System.out.print(i);
    //     i++;
    // } while(i<10);
     
    // }

    // Scanner sc = new Scanner(System.in);
    // System.out.print("which table do you wants: ");
    // int j = sc.nextInt();
    // for(int i=1;i<=10;i++){
    //     System.out.println(i*j);
    // }

     Scanner sc = new Scanner(System.in);
     System.out.print("write the table which you wants: ");
     int a = sc.nextInt();
     for(int i=1;i<=10;i++){
        System.out.println(i*a);

     }
    }
}

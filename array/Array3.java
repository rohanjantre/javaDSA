import java.util.*;
public class Array3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("what is the size of arry do you need: ");
       int size = sc.nextInt();
       
       int marks[]= new int[size];
       //for input
       System.out.print("Write the marks one by one: ");
       for(int i=0;i<=size-1;i++){
       
       marks[i]=sc.nextInt();
       }

       //outputs

       for(int i=0;i<=size;i++){
        System.out.println(marks[i]);
       }
    }
}

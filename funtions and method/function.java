import java.util.*;

public class function {
  //function is in the stack formation
  //function store in the stack frame

//     public static void printName(String name){
//       System.out.print(name);
//       return;
//     }
// public static void main(String[] args) {
//     System.out.print("Write Your name in the system: ");
//     Scanner sc = new Scanner(System.in);
//     String name = sc.next();
//     printName(name);

//   }
    
    public static void PrintName(int a,int b){
       a =10;
      //  b=0;
      int c=a+b;
      System.out.println("this is the value of the c::");
      System.out.println(c);
    }

    //this is the main funtion in this code
    public static void main(String[] args) {
      System.out.println("this is the starting line of the data");
      PrintName(20, 20);
      PrintName(0,0);
    }
}
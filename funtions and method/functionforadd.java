import java.util.*;


public class functionforadd {

   // public static void AddNum(int a , int b){
   //    int c = a+b;
   //    System.out.println(c);
   // } 
   // public static void main(String[] args) {
   //  Scanner sc = new Scanner(System.in);
   //  System.out.println("enter the value One:");
   //  int a = sc.nextInt();
   //  System.out.println("Second value");
   //  int b = sc.nextInt();
   //  AddNum(a, b);

   // }
   public static void addNum(int a , int b ){
      int c = a+b;
      System.out.print(c);
   }
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Frist number to addintion:");
    int e = sc.nextInt();
    System.out.print("second number to addition: ");
    int d =sc.nextInt();

    addNum(e, d);

   }
    
}
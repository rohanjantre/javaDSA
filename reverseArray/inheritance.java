import java.util.*;

class Animal{
    void Sum(int a , int b){
     int c = a+b;
     System.out.println("the Sum of the number:"+c);  
    }
}

class Dog extends Animal{
    void Minus(int c ,int d){
        int m = c-d;
        System.out.println("the Minus of the number:"+m);
    }
}

public class inheritance {
   public static void main(String[] args) {
       Dog d = new Dog();

       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the Frist Value:");
       int a = sc.nextInt();
       System.out.print("Enter the Secode Number:");
       int b = sc.nextInt();

       d.Sum(a, b);
       d.Minus(a, b);
           
   }
}
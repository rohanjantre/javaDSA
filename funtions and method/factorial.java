import java.util.*;
//this is the consepts of the recursion in the java
public class factorial {
    // public static void Factorialfun(int a){
    //     int fac =1;
    //     for(int i = a; i >= 1; i--){
    //         fac=fac*i;

    //     }
    //     System.out.println(fac);
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Which number factorial do you need?:");
    //     int a = sc.nextInt();
    //     Factorialfun(a);
    // }
    public static void Factorialfun(int a ){
        int fac = 1;
        for(int i=a;i>=1;i--){
          fac=fac*i;
        
        }
        System.out.print(fac);

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("which number factorial do you need:");
        int a = sc.nextInt();
        Factorialfun(a);

    }
    
}
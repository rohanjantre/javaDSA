import java.util.*;
public class Recursion{
    public static void PrintNum(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        PrintNum(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        PrintNum(n);
    }
}

//do code for the 1 to 5


import java.util.*;

public class Tempfile {
    public static void printNum(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printNum(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Reverse Number from this :");
        int a = sc.nextInt();
        printNum(a);
        System.out.println("working stop");
    }
}
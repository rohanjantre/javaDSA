import java.util.Scanner;

public class Newfile {
    public static void main(String[] args) {
        int a[] = {
                10, 20, 403, 403, 04, 2, 1, 3, 4, 32, 54, 21
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("which number do you need to find : ");
        int j = sc.nextInt();

        for (int i = 1; i < a.length - 1; i++) {
            if (i < 10) {
                if (j == a[i]) {
                    System.out.println("yes you guess write number");
                    return;
                }
            } else {
                System.out.println("we do not fount it");
            }

        }

    }
}

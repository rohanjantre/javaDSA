import java.util.Scanner;
//voting code is here
public class Oting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write the value of the a : ");
        int a = sc.nextInt();
        if(a>0 && a<100){

        if(a>=18){
            System.out.print("yes person can vote");
        }
        else{
            System.out.println("the person age is small not eligible for Voting");
        }

        }else{
            System.out.println("age should be the under the 0 to 100");
        }
    }
}

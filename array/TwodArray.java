import java.util.Scanner;

public class TwodArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write the value of Row: ");
        
        int row = sc.nextInt();
        System.out.print("Write the value of the cloum: ");
        int coloum = sc.nextInt();

        int [][] numbers = new int[row][coloum];
        for(int i=0;i<row;i++){
           for(int j=0;j<coloum;j++){
             numbers[i][j]=sc.nextInt();
           }
        }
        
        for(int i=0;i<row;i++){
            for(int j=0;j<coloum;j++){
                System.out.print(numbers[i][j]);
            }
            System.out.println(" ");
        }
        

    }
}

//for the inputs :numbers[i][j]=sc.nextInt();



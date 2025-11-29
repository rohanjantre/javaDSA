// // Print sum of frist n Natural number
// public class Question1 {
   
//     public static void PrintNum(int n,int sum){
        
//         if(n==0){
//             return;
//         }
        
//         sum = sum + n;
//         System.out.println(sum);
//         PrintNum(n-1, sum);

//     }

//     public static void main(String[] args) {
        
//         int n= 5;
        
//         PrintNum(n,0);

//     }

// }


//this is another method to do this same
public class Question1 {
    public static void PrintNum(int i,int n, int sum){
        if(i == n){
            sum=sum+i;
            System.out.println(sum);
            return;
        }
        sum=sum+i;
        PrintNum(i+1, n, sum);
    }
  
    public static void main(String[] args) {
        PrintNum(1, 5, 0);
    }
}
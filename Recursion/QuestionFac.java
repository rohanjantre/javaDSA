public class QuestionFac {
   public static int PrintNum(int n){
     if(n==1 || n==0){
        return 1;
     }
     int fac = PrintNum(n-1);
     int facn = n * fac;
     return facn;
   }
   public static void main(String[] args) {
    int n= 5;
    int ans =PrintNum(n);
    System.out.println(ans);
   }
    
}

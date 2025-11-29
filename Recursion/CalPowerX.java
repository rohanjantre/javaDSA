public class CalPowerX {
    public static int Calpower(int x , int n){
     if(x==0){
        return 0;
     }
     if(n==0){
        return 1;
     }
     int xPow1 = Calpower(x, n-1);
     int xP = x * xPow1;
     return xP;
    }
    public static void main(String[] args) {
        int x=2;
        int n=5;
        int ans =  Calpower(x, n);
        System.out.println(ans);
    }
}

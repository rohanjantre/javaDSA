
class Calculation{
    int Add(int a,int b){
        int c = a+b;
        System.out.println(c);
        return 0;
    }

    int Sub( int a, int b ){
      int c = a - b;
      System.out.println(c);
      return 0;
    }
}

public class smallExample {
   public static void main(String[] args) {
     Calculation c = new Calculation();
     c.Add(20, 10);
     c.Sub(40, 50);
   }
    
}

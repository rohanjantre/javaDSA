class India{
    void Adding(int a, int b){
        int c = a+b;
        System.out.println(c);
        return;
    }
    void Subtractiong(int a,int b){
        int c = a-b;
        System.out.println(c);
        return;
    }
}

class Recursion{
   void Ten(int j){
    if(j==0){
      return;
    }
    System.out.println(j);
    Ten(j-1);
  }
}
public class inheritance {
  public static void main(String[] args) {
   India i = new India();
   i.Adding(288, 45);
   i.Subtractiong(90,8); 
   Recursion r = new Recursion();
   r.Ten(20);

  }
}
public class WithoutForLoop {
  //make the one To Ten without using forLoop
    static void OneToTen(int i,int j ){  
      if(i==0){
        return;
      }
      System.out.println(j);
      OneToTen(i-1,j+1);
    }

    public static void main(String[] args) {
      OneToTen(10,1);

    }
}

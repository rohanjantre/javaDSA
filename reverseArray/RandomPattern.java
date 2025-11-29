public class RandomPattern{
    // public static void main(String[] args) {
    //  for(int i=0;i<4;i++){
    //  for(int j=4;j>i;j--){
    //   System.out.print(" ");
    //  }
    //  for(int k=0;k<2*i-1;k++){
    //     System.out.print("0");
    //  }
    //  System.out.println(" ");
    //  }
    // }
    

    //Odd Number Code 
   public static void main(String[] args) {
    for(int i=1;i<100;i++){
        int n =i*2-1;
        if(n%5==0){
        System.out.println(n);
        }
    }
   }
}
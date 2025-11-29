public class ArrayOpp{
    public static void main(String[] args) {
     String name ="Rohan Jantre";
     
     for(int i=0;i<name.length();i++){
        System.out.print(name.charAt(i));

         if(name.charAt(i)==' '){
          for(int j=name.length()-1;j>i;j--){
            System.out.print(name.charAt(j));
          }
          return;
         }
     }
    }
}

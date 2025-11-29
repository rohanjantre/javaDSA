public class index {

 public static void printPenctuation(String str,String perm){
    if(str.length()==0){
      System.out.println(perm);
      return;
    }
  for(int i=0;i<str.length();i++){
    char CurrentChar = str.charAt(i);
    String newStr=str.substring(0, i)+str.substring(i+1);
    printPenctuation(newStr, perm+CurrentChar);

  }
 }   
 public static void main(String[] args){
    String str="ABC";
    printPenctuation(str,"");
 }
}



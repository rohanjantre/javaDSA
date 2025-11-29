public class FindOccurance {
   public static int frist= -1;
    public static int last= -1;
    public static void FindOccuranceOne(String str, int idx, char element){
        if(idx==str.length()){
            System.out.println(frist);
            System.out.println(last);
            return;
        }
        char currentChar = str.charAt(idx);
        if(currentChar == element){
            if(frist==-1){
                frist= idx;
            }
            else{
                last = idx;
            }
        }
        FindOccuranceOne(str,idx+1,element);
    }
    
    public static void main(String[] args) {
        String str1="abaacdaefaah";
        FindOccuranceOne(str1, 0, 'a');
    }
}

public class understandIndexOf {
    public static void main(String[] args) {
        String name="rohan";
        for(int i=0;i<name.length();i++){
            int Index = name.indexOf(name.charAt(i));
            System.out.print(Index);
        }
       
    }
}

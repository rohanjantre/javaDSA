public class Reverse {
    public static void main(String[] args) {
       StringBuilder sb = new StringBuilder("Ralma");
        for(int i=0;i<=sb.length()/2;i++){
         int front=i;//0
         int back= sb.length()-i-1;//2
         
         char frontChar = sb.charAt(front);
         char backChar = sb.charAt(back);

         sb.setCharAt(front, backChar);
         sb.setCharAt(back, frontChar);

        }
     System.out.print(sb);
}
}

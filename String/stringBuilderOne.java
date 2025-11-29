import java.util.*;
public class stringBuilderOne {
    public static void main(String[] args) {
        //string is the immutable
        // StringBuilder sb = new StringBuilder("Tony");
        // System.out.println(sb);
        // System.out.println(sb.charAt(0));
        //now builder have the setchar aslo
        // sb.setCharAt(0, 'p');
        // System.out.println(sb);
        // sb.insert(0, 's');
        // System.out.println(sb);
        // sb.delete(0, 2);
        // System.out.println(sb);
        // sb.append("boy");
        // System.out.println(sb.length());

        // String r ="ram is the busy person";
        // Scanner sc = new Scanner(System.in);
        // String r = sc.nextLine();
        // System.out.println(r);

        StringBuilder sb=new StringBuilder("hello");

        for(int i=0;i<=sb.length()/2;i++){
            int front=i;
            int back=sb.length()-1-i;

            char frontChar=sb.charAt(front);
            char backChar= sb.charAt(back);


            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);

        }

        System.out.println(sb);
    }
}

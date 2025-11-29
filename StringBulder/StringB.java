import java.util.*;

class StringB{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tom");
        System.out.println(sb.charAt(0));

        //setchar
        sb.setCharAt(0, 'p');
        System.out.println(sb);

        //insert
        sb.insert(0, 's');
        System.out.println(sb);

        //delete
        sb.delete(0, 2);
        System.out.println(sb);

        //append
        sb.append("f");
        System.out.println(sb);

        //.len
        
        System.out.println(sb.length());



    }
}
public class stringCompare {
    public static void main(String[] args) {
        String name="rohan";
        String name2="rohan";

        if(name.compareTo(name2)==0){
            System.out.println("The same String name");
        }
        else if (name.compareTo(name2)>0) {
            System.out.println("String 1 is greater");
            //this  comparison is on the basis of the alphabetical order
        }
        else if(name.compareTo(name2)<0){
            System.out.println("String 2 is greater");
        }
        else{
            System.out.print("Something went wrong");
        }
    }
}

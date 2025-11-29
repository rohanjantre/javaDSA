public class solidRhombus {
    public static void main(String[] args) {
        int n = 5;
        for(int i=1;i<=n;i++){
            int spaces= 2*(n-i);
            for(int j=1;j<=spaces;j++){
                System.out.print(" ");
            }
            System.out.println("****");
            
        }
    }
}

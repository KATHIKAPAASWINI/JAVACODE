public class pattern1 {
    public static void main(String[] args) {
        int n=6;
        int s=1;
        for (int i = 1; i <=n; i++) {
            for (int j= i; j<=n; j++) {
                System.out.print(" " );
            
                
            }
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
                s++;
                
            }
            System.out.println();
            
        }
    }
}
    


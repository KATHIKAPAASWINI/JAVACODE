import java.util.Scanner;

public class toggle{
    
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
         int temp=a;
         int bitcount=0;
         while(temp!=0){
            bitcount++;
            temp=temp>>1;
         }
         int mask=(1<<bitcount)-1;//2 power n means "1<<bitcount"
         int ans=a^mask;
        
        System.err.println(ans);
        
    }
}
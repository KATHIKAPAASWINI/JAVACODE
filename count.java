import java.util.Scanner;
public class count {
     public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=s.nextInt();
        }
        int c=1;
        int prevsmax=arr[0];
        for (int i = 1; i <a; i++) {
            if(arr[i]>prevsmax){
                c++;
                prevsmax=arr[i];
            }
            
        }
        System.out.println(c);
 }
}

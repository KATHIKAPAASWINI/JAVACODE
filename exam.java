import java.util.*;
public class exam {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for (int  i= 0;  i<a; i++) {
            arr[i]=s.nextInt();
        }
        int evencount=0;
        int oddcount=0;
         for (int  i= 0;  i<a; i++) {
            if(arr[i]%2==0){
                evencount++;
            }else{
                oddcount++;
            }
        }
        System.out.println("evencount:"+evencount);
        System.out.println("oddcount:"+oddcount);
     }
}


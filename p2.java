import java.util.*;
public class p2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i=0; i<arr.length; i++) {
            arr[i]=s.nextInt();
        }
            int j=0;
             for(int i=0; i<arr.length; i++) {
             if(arr[i]!=0){
               int temp=arr[j];
              arr[j]=arr[i];
              arr[i]=temp;
              j++;
           }}
            for( int num:arr){
    
             System.err.println(num);
            }
        
     }
    
}

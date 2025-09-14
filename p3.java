import java.util.Arrays;
import java.util.Scanner;
public class p3 {
    
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i=0; i<arr.length; i++) {
            arr[i]=s.nextInt();
        }
        int prevs=0;
        for(int i=arr.length-1;i>=0;i--){//for(int i=0; i<arr.length; i++) {
            if(arr[i]==0){
                prevs++;
            }else{
                if(prevs>0){
                arr[i+prevs]=arr[i];//arr[i-prevs]=arr[i]; for placing zeros lastin array
                arr[i]=0;
            }
             System.err.println(Arrays.toString(arr));
        }
        }
       
}   }

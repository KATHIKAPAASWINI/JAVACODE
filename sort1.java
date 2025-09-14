import java .util.*;
public class sort1 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=s.nextInt();
        }
       int j=0;
        int k=a-1;
         for(int i=0;i<a;i++){
            while(i<k){
                if(arr[i]==1){
                i++;
               }else{
                if(arr[i]==0){
                    arr[i]=arr[i]+arr[j];
                    arr[j]=arr[i]-arr[j];
                    arr[i]=arr[i]-arr[j];
                    j++;
                    i++;
                }else{
                    arr[i]=arr[i]+arr[k];
                    arr[k]=arr[i]-arr[k];
                    arr[i]=arr[i]-arr[k];
                    k--;
                }
            }
            
        }
    }
    System.out.println(Arrays.toString(arr));
       
    }
}

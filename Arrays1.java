import java.util.*;
public class Arrays1 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i = 0; i <=arr.length-1; i++) {
            arr[i]=s.nextInt();
        }
        int res=arr[0];
        for (int i = 0; i <=arr.length-1; i++) {
            if(arr[i]<res){//to find the gratest value in array
                res=arr[i];
            }else{
                res=res;
            }
        }
        System.out.println(res);
          
    }
}
        
            
        
         



        



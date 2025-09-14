import java.util.*;
public class matrix2 {
    public static void main(String[] args) {
      Scanner s=new Scanner(System.in);
      int n=s.nextInt();
     
      int[][] arr=new int[n][n];
      int sum=0;
      for(int i=0;i<n;i++){
         for (int j=0;j<n;j++){
            arr[i][j]=s.nextInt();
         }
      }
      for(int i=0;i<n;i++){

            sum+=arr[i][i];
            sum+=arr[i][n-1-i];
           
         }
      
      if(n%2==1){
         sum-=arr[n/2][n/2];
      }
      
     
      System.out.println(sum);
      
    }
   }

import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner s=new Scanner(System.in);
      int n=s.nextInt();
      int[][]  num1=new int[n][n];
      int [][] num2=new int[n][n];
      int[][] res=new int[n][n];
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            num1[i][j]=s.nextInt();
        }
      }
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            num2[i][j]=s.nextInt();
        }
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            res[i][j]=num1[i][j]-num2[i][j];
        }
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
    System.out.println(res[i][j]);
        }
    }
}

}
import java.util.Scanner;//total sum

public class Arrays2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i = 0; i <=arr.length-1; i++) {
            arr[i]=s.nextInt();
        }
        int sum=0;
        for (int i = 0; i <=arr.length-1; i++) {
            sum+=arr[i];
        }
        System.out.println(sum);
}}


import java.util.Scanner;//reverse array

public class Arrays4 {
    
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int arr[]=new int[a];
        for(int i = 0; i <=arr.length-1; i++) {
            arr[i]=s.nextInt();
        }
        int l=0;
        int r=a-1;
        while(l<r){
            arr[l]=arr[l]+arr[r];
            arr[r]=arr[l]-arr[r];
            arr[l]=arr[l]-arr[r];
            l++;
            r--;
        }
        for(int num:arr){
        
        System.out.println(num);
        }
}
}



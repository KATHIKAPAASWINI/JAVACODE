import java.util.*;
public class accentre{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int r=s.nextInt();
        int unit=s.nextInt();
        int arr[]=new int[n];
        for(int i = 0; i <n; i++) {
            arr[i]=s.nextInt();
        }
        int collected=0;
        int foodrequired=r*unit;
        for (int i =1; i <n; i++) {
            while(collected<foodrequired){
                 collected+=arr[i];
                i++;
            }
            if(collected==foodrequired){
                System.out.println(arr[i]);
            }else if(n==0){
                System.out.println("-1");
            }else{
                System.out.println("0");
            }
        }
        }
    }


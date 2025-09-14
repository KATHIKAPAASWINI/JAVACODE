import java.util.*;
class p1{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int v,w;
        v=s.nextInt();
         w=s.nextInt();
         int fw=w/2-v;
         int wh=v-fw;
         if(fw>0 && w>0){
            System.out.print(wh+" "+fw);
        
         }else{
            System.out.print("-1");
         }
        
    }


}


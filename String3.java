import java.util.*;
public class String3 {
    public static void main(String[] args) {
         Scanner s=new Scanner(System.in);
         String a=s.nextLine().toLowerCase();
         String v=" ";
         String c=" ";
         for(char ch:a.toCharArray()){
            //if(ch>='a' && ch<='z'){
            if("aeiou".indexOf(ch)!=-1){
                v+=ch;
            }else{
                c+=ch;
            }
         
    }
    System.out.println(v+" "+c);
}
}


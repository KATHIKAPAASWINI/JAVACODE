public class string2 {
    public static void main(String[] args){
        String s="listen";
        String b="";
        for (int i=s.length()-1;i>=0; i--) {
            b+=s.charAt(i);
        }
        if(s.equals(b)){
                System.out.println("Palindrome");
            }else{
                System.out.println(" not Palindrome");
            
            
        }
        System.out.println();
    }
}

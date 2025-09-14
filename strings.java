public class strings {
    public static void main(String[] args){
        String s="teacher";
        String b="";
        for (int i=s.length()-1;i>=0; i--) {
            b+=s.charAt(i);
            
        }
        System.out.println(b);

    }
}

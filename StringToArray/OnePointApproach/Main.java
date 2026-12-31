import java.util.*;
class Palindrome{
    public boolean check(String str){
        char[] ch=str.toCharArray();
        for(int i=0;i<ch.length/2;i++){
            if(ch[i]!=ch[ch.length-i-1]){
                return false;
            }
        }
        return true;
    }
}
class Main {
    public static void main(String[] args){{
        Palindrome pa=new Palindrome();
        if(pa.check("madam")){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }}
}


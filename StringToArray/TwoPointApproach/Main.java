import java.util.*;
class Palindrome{
    public boolean check(String str){
        char[] ch=str.toCharArray();
        int left=0;
        int right=ch.length -1;
        while(left<right){
            if(ch[left]!=ch[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
class Main {
    public static void main(String[] args){{
        Palindrome pa=new Palindrome();
        if(pa.check("Madam")){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }}
}


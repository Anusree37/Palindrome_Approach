class Palindrome{
    public String fun(String str){
        if(str.length()==0){
            return "";
        }
        String rev=fun(str.substring(1)) + str.charAt(0);
        return rev;
    }
}
class Main{
    public static void main(String[] args){
        Palindrome p=new Palindrome();
        String str="Madam";
        String rev=p.fun(str);

        if(str.equals(rev)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}
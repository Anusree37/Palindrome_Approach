class Palindrome{
    public boolean check(String st){
        String str=st.toLowerCase();
        int n=str.length();
        for(int i=0;i<n/2;i++){
            if(str.charAt(i)!=str.charAt(n-i-1)){
               return false;
            }
        }
        return true;
    }
}
class Main{
    public static void main(String[] args){
        Palindrome pa=new Palindrome();
        //if(pa.check("madam")){
        //if(pa.check("Madam")){
        if(pa.check("@madam@")){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}
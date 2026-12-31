class Palindrome{
    public boolean check(String st){
        String str=st.toLowerCase();
        int left=0;
        int right=str.length()-1;

        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }
            else {
                left++;
                right--;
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
        if(pa.check("123 madam 321")){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    } 
}


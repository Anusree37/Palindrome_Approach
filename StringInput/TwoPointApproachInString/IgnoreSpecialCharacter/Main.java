
class Palindrome{
    public boolean check(String str){
        int left=0;
        int right=str.length()-1;
        while(left<right){
            while(left<right && !Character.isLetter(str.charAt(left))){
                left++;
            }
            //while(left<right && !Character.isLetterOrDigit(str.charAt(left)))
            while(left<right && !Character.isLetter(str.charAt(right))){
                right--;
            }
            if(str.toLowerCase().charAt(left)!=str.toLowerCase().charAt(right)){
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
        //if(pa.check("@madam@")){
        //if(pa.check("@madam@@")){ // 
        if(pa.check("Madam123")){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    } 
}


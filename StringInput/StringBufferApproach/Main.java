class Palindrome{
    public void check(String str){
        StringBuffer sb=new StringBuffer(str);
        String rev=sb.reverse().toString(); 
        //if(str.equals(rev)){
        //if(str.equalsIgnoreCase(rev)){
        //if(str.equals(rev)){
        if(str.equals(rev)){
            System.out.println("The given string is a palindrome");
        }
        else{
            System.out.println("The given string is not a palindrome");
        }
   }
}

class Main{
    public static void main(String[] args){
        Palindrome pa=new Palindrome();
        //pa.check("madam");
        //pa.check("Madam");
        //pa.check("@ madam @");
        pa.check("@madam123");

    }
}
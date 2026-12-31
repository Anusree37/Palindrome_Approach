class Palindrome{
    public void check(int num){
        int rev=0;
        int temp=num;
        while(num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        if(temp==rev){
            System.out.println("The given number is a palindrome");
        }
        else{
            System.out.println("The given number is not a palindrome");
        }
    }
}
class Main{
    public static void main(String[] args){
        Palindrome pa=new Palindrome();
        pa.check(121);
    }
}

class Palindrome{
public static void main(String[] args){
int n=222;
int original=n;
int rev=0;
while (n>0) {
  int digit=n%10;
  rev=rev*10+digit;
  n=n/10;
} 
if (original==rev) {
  System.out.print("The given number is a palindrome");
} else {
  System.out.print("The given number is not a palindrome");
}
}
}
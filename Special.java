class Special{
public static void main(String[] args) {
int n=4235;
int sum=0;
while (n>0) {
  int digit=n%10;
  sum=sum+digit;
  n=n/10;
}
if (sum%2==0) {
  System.out.print("It is a special  number");
} else { 
  System.out.print("It is not a special number");
}
}
}

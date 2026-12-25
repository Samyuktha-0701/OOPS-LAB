class Even{
public static void main(String[] args){
int n=11;
int sum=0;
for (int i=1;i<=n;i++) {
   if (i==1 || i%2==0 || i==n) {
       sum=sum+i;
   }
}
System.out.print("Sum of the even numbers from 1 to that number="+sum);
}
}

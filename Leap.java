class Leap{
public static void main(String[] args){
int year=2004;
if (year%400==0 || (year%4==0 && year%100!=0)){
  System.out.print("it is a leap year");
} else{
   System.out.print("not a leap year");
}
}
}
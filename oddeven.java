import java.util.*;
public class oddeven{
    public static void main(String[]args){
    Scanner scan=new Scanner(System.in);
    System.out.println("enter a number to check whether odd or even");
    int a= scan.nextInt();
    if ( a%2==0){
        System.out.println("number is even");
    }else{
        System.out.println(" number is odd");
    }
}
}
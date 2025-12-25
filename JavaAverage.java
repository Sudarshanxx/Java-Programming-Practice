import java.util.*;
public class JavaAverage{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int A=sc.nextInt();
        System.out.println("Enter the value of A:"+A);
        int B=sc.nextInt();
        System.out.println("Enter the value of B:"+B);
        int C=sc.nextInt();
        System.out.println("Enter the value of C:"+C);

        int Average=(A+B+C)/3;
        System.out.println("Average of 3 numbers is:"+Average);

    }
    
}
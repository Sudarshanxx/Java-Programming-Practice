import java.util.*;
public class JavaOperators{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter A");
        int A=sc.nextInt();
        System.out.println("Enter B");
        int B=sc.nextInt();
        System.out.println("Addition");
        System.out.println(A+B);
        System.out.println("Subtraction");
        System.out.println(A-B);
        System.out.println("Multiplication");
        System.out.println(A*B);
        
        System.out.println("Divison");
        System.out.println(A/B);
        System.out.println("Modulo");
        System.out.println(A%B);
     
      //unary operators

        int C=sc.nextInt();
        int p=C++;
        System.out.println(p);
        
      
        
        


    }
}
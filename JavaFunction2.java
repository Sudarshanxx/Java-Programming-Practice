import java.util.*;
public class JavaFunction2{
    public static int factorial(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
    return f;//factorial
    }
    public static void main(String args[]){
        
        System.out.println(factorial(4));
        System.out.println(factorial(5));


    }
}
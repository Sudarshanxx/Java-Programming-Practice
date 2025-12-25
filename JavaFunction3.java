import java.util.*;
public class JavaFunction3{
    public static int binoCoeff(int n,int r){
         int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
       
        int fact_n=factorial(n);
         int fact_r=factorial(r);
         int fact_nmr=factorial(n-r);
        int binoCoeff=fact_n/(fact_r*fact_nmr);
        return binoCoeff;
    }
    public static void main(String args[]){
        System.out.println(binoCoeff(2,3));
    }
}
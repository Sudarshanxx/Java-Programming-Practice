import java.util.*;
public class JavaFunction8{
    public static int decToBin(int n){
        int myNum=n;
        int pow=0;
        int binNum=0;
        while(n>0)
        {
         int rem=n%2;
         binNum=binNum+(rem*(int)Math.pow(10,pow));
         pow++;
         n=n/10;

        }
        System.out.println("binary to dec"+myNum+"="+binNum);
        return myNum;
    }

public static void main(String args[]){
    decToBin(5);
}
}
import java.util.*;
public class JavaStar1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=4;
        for(int line=1; line<=n;line++){
            for(int star=1; star<=(4-line+1);star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
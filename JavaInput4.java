import java.util.*;
public class JavaInput4{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float r=sc.nextFloat();
        float h=sc.nextFloat();
        float area=3.14f*r*r*h;
        System.out.println(area);
    }
}
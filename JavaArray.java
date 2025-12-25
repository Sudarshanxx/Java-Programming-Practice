import java.util.*;
public class JavaArray{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int marks[]=new int[100];
        marks [0]=sc.nextInt();//Phy
        marks [1]=sc.nextInt();//Math
        marks [2]=sc.nextInt();//Sci

        System.out.println("Phy=" +marks[0]);
        System.out.println("Math=" +marks[1]);
        System.out.println("Sci=" +marks[2]);


        marks[2]=marks[2]+6;
         System.out.println("Sci=" +marks[2]);
         
        
        int percentage=(marks[0]+marks[1]+marks[2])/3;
        System.out.println("percentage of 3 subjects="+percentage);

        System.out.println("lenght of array="+marks.length);



         


    }
}
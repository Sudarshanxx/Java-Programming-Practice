import java.util.*;
public class JavaArray1{
    public static void update(int marks[],int nonchangeable){
         nonchangeable=10;
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;
             
       }
    }
    public static void main (String args[]){
        int marks[]={99,88,98};
        update(marks, nonchangeable);
        int nonchangeable=5;
        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]+"");
            System.out.println(nonchangeable);
            
        }
        System.out.println();
    }

}

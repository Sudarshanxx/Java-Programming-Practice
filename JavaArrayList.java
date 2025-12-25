import java.util.ArrayList;
//or import java.util.*;
public class JavaArrayList{
    public static void main(String args[]){
        //Java Collection framework
        //ClassName Object Name= new ClassName();
        ArrayList<Integer>list=new ArrayList<>();
        ArrayList<String>list1=new ArrayList<>();
        ArrayList<Boolean>list2=new ArrayList<>();

        //Operations
        //ADD
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);
    

        //Get
        /*int element=list.get(2);
        System.out.println(element);*/
        
        //Remove
        list.remove(1);
        System.out.println(list);
      
        //Set
        list.set(2,55);
        System.out.println(list);

        //Contains
        System.out.println(list.contains(1));
        System.out.println(list.contains(54));


    }
}
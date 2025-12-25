import java.util.ArrayList;
public class JavaArrayListQ1{

public static boolean lonelyNumbers(ArrayList<Integer>A){
    int nums=0;
      for(int i=0;i<A.size();i++){
        if((A.get(i)+1) && (A.get(i)-1)){
            nums=true;
        }

      }
      return false;
}



    public static void main (String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(10);
        list.add(8);
        list.add(5);
        list.add(6);
        System.out.println(lonelyNumbers(list));
    } 
}
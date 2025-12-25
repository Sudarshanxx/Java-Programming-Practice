import java.util.*;

public class Hashmap{
    public static void main(String args[]){
        //create
        //HashMap yala as lihaych  nhiter error yenar
        HashMap<String, Integer>hm=new HashMap<>();

        // insert-0(1)
        hm.put("India",100);
         hm.put("China",150);
        hm.put("Russia",50);
       
        System.out.println(hm);

        //Get--0(1)
        int population=hm.get("India");
        System.out.println(population);
        System.out.println(hm.get("us"));
        //usme present nhi honga to null vlaues ayegi op mai

        //containsKey-0(1)  true false retun karega
        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("us"));


        //remove-0(1)
        System.out.println(hm.remove("China"));
        System.out.println(hm);
       
       //Size
       System.out.println(hm.size());
      
      //Is Empty
      System.out.println(hm.isEmpty());

      //clear
      hm.clear();
       System.out.println(hm.isEmpty());
      




    }
}
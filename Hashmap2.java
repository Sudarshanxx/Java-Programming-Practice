import java.util.*;
public class Hashmap2{
    public static void main (String args[]){
        HashMap<String,Integer>hm=new HashMap<>();
        hm.put("India",100);
        hm.put("China",150);
        hm.put("US",50);
        hm.put("Russia",250);
        hm.put("Nepal",300);

        //Iterte
        Set <String> keys=hm.keySet();
        System.out.println(keys);

         for(String k: keys){
            System.out.println("key="+k+ ",value="+hm.get(k));
         }
    }
}
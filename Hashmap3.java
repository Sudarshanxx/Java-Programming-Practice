import java.util.*;

public class Hashmap3{
    static class HashMap<K,V>{//genric variables hai ye dono--general hai konse bhi data type ho skta hai
    private class Node{
        K key;
        V value;

        public Node(K key, V value){
            this.key= key;
            this.value=value;
        }

    }
    private int n; //n
    private int N;
    private LinkedList<Node> buckets[];  //N= buckets.length yahape linkedlist ko data bol diya bucket arr ko kyuki apne ko pata hai arry ke andar nodes hai ll ki form mai
   
   @SuppressWarnings("unchecked")//warnings nhi ayegi faltu isse
   public HashMap(){
    this.N=4;
    this.buckets=new LinkedList[4];
    for(int i=0;i<4;i++){
        this.buckets[i]=new LinkedList<>();
    }
   }

   private int hashFunction(K key){//bucket index de denge
    int hc=kye.hashCode();
    return Math.abs(hc)%N;
   }
   
   private int searchInLL(K key, int bi){
    LinkedList<Node>ll= buckets[bi];
    int di=0;

    for(int i=0;i<ll.size();i++){
        Node node=ll.get(i);
        if(node.key==key){
            return di;
        }   
        di++; 
        }
        return -1;
   }

    public void rehash(){
        LinkedList<Node> oldBuck[]=buckets;
        buckets=new LinkedList[N*2];
        N=2*N;
        for(int i=0;i<buckets.length;i++){
            buckets[i]=new LinkedList<>();
        }

        //nodes --> add in bucket
        for(int i=0; i<oldBuck.length;i++){
            LinkedList<Node>ll=oldBuck[i];
            for(int j=0;j<ll.size();j++){
                Node node=ll.remove();
                put( node.key, node.value);
            }
        }
    }

    public void put(K key, V value){//O(lmda)=0(1)
        int bi= hashFunction(key);
        int bi=searchInLL(key. bi);

        if(di!=-1){
            Node node= buckets[bi].get(di);
            node.value=value;
        }else{
            buckets[bi].add(new Node(key, value));
            n++;
        }

        double lambda=(double)n/N;
        if(lambda>2.0){
            rehash(); 
        }
    }
    public boolean containsKey(K key){
         int bi= hashFunction(key);
        int bi=searchInLL(key. bi);

        if(di!=-1){
            return true;
        }else{
            return false;
        }

    }
    public V remove(K key){
        int bi= hashFunction(key);
        int bi=searchInLL(key. bi);

        if(di!=-1){
            Node node= buckets[bi].remove(di);
            n--;
             return node.value;
        }else{
            buckets[bi].add(new Node(key, value));
            n++;
        }
    }

    public V get(K key){
           int bi= hashFunction(key);
        int bi=searchInLL(key. bi);

        if(di!=-1){
            Node node= buckets[bi].get(di);
             return node.value=value;
        }else{
            return null;
    }
    }
    public ArrayList<K> keySet(){
        ArrayList<K> keys=new ArrayList<>();

        for(int i=0;i<buckets.length;i++){
            LinkedList<Node> ll=buckets[i];
            for(Node node:ll){
                keys.add(node.key);
            }
        }
        return keys;
    }

    public boolean isEmpty(){
         return n==0;
    }
    }
    
    public static void main (String args[]){
        HashMap<String, Integer>hm=new HashMap<>();
        hm.put("India", 100);
        hm.put("China",150);
        hm.put("US",50);
        hm.put("Nepal",5);
        
        ArrayList<String> keys=hm.keySet();
        for(String key: keys){
            System.out.println(key);

        }
        

    }
}
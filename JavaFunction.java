public class JavaFunction{
    public static  void printHelloWorld(){
       
        System.out.println("Hello World");
        System.out.println("Hello World");
         
    

        
    }
    public static void main(String args[]){
        printHelloWorld();
         int a=5;
        int b=10;
        swap(a,b);

            
        }

    //swap
    public static void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println(a);
        System.out.println(b);

    }
  /*  public static void main(String args[]){
        int a=5;
        int b=10;
        swap(a,b);

    }*/
}
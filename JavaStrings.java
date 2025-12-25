public class JavaStrings{
   public static void printletters(String str){
        for(int i=0;i<str.length();i++){
        System.out.print(str.charAt(i)+" ");
      }
         System.out.println();
      }
    public static void main(String args[]){

     
     /*   char arr[]={'s','s','s','s'};
        String str="abcd";
        String str2=new String("xyxz");
        
        //Input output
      Scanner sc=new Scanner(System.in);
      
        String name;
        name=sc.next();
        System.out.print(name);*/
      
       //String fullName="tony stss";
       //System.out.println(fullName.length());

       //concatenation
       String firstName="Sudarshan";
       String lastName="Tayde";
       String fullName=firstName +" "+ lastName;
       printletters(fullName);
       
    }

}
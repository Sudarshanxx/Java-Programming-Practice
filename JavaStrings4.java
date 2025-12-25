public class JavaStrings4{
    public static String substring( String str,int si,int ei){
    String substr="";
    for(int i=si;i<ei;i++) {
        substr+=str.charAt(i);
    }
    return substr;
    }   
 public static void main (String args[]){
        String substr="Helloworld";
       //System.out.println(substring(substr,0,5));
      System.out.println(substr.substring(0,5));

    }
}
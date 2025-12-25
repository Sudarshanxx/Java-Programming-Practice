import java.util.*;
public class JavaStrings1{
public static boolean isPallindrome(String str){
    int n=str.length();
    for(int i=0;i<str.length()/2;i++){
        if(str.charAt(i)!=str.charAt(n-1-i)){
            //not a pallindrome
            return false;
        }
    }
    return true;
}
public static void main(String args[]){
    String str="racecar  ";
    System.out.println(isPallindrome(str));
}
     
}
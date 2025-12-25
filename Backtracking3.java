public class Backtracking3{
    public static void findPermutations(String str,String ans){
        //Base Case
        if(str.length()==0){
            System.out.println(ans);
            return;

        }

        //recursion case
        for(int i=0; i<str.length();i++){
            char curr=str.charAt(i);
            //abcde=> "ab" +"de"="abde" to remove c ye tarika
            String newStr=str.substring(0,i)+str.substring(i+1);
            findPermutations(newStr, ans+curr);
        }

    }
    public static void main  (String args[]){
        String str="abc";
        findPermutations(str," ");

    }
}
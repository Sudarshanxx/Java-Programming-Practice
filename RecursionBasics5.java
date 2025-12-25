public class RecursionBasics5{
    public static int tilingProblem(int n){
        //2 *n (floor Size)
        //base case
        if(n==0 || n==1){
            return 1;
        }
         
         //kaam
         // vertical choice
         int fnm1=tilingProblem(n-1);
         //horizontal Choice
         int fnm2=tilingProblem(n-2);
         int totways=fnm1+fnm2;

         return totways; 
    }
    public static void main (String args[]){
        System.out.println(4);
    }
}
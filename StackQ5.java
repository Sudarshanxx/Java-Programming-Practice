import java.util.*;
public class StackQ5{
    public static void main(String args[]){
        int arr[]={0,9,3,2,1};
        Stack<Integer>s=new Stack<>();
        int nxtGreater[]= new int [arr.length];

        for(int i=arr.length-1; i>=0; i--){
            //1while
            while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
                s.pop();
            }

            //2 if-else
            if(s.isEmpty()){
                nxtGreater[i]= -1;

            }else{
                nxtGreater[i]=arr[s.peek()];
            }

            // push in s
            s.push(i);
        }
       for (int i=0; i<nxtGreater.length; i++){
            System.out.print(nxtGreater[i]+" ");

        }
        System.out.println();
    }

       //next Greater Right
       //next Gretater Left
       //Next Smaller Right
       //Next smaller left

}
import java.util.*;
public class JavaPrac{
    public static void selectionsoort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minPos=i;
            for(int j=i+1;j<arr.length;j++){
              if(arr[minPos]<arr[j]){
                minPos=j;
              }
            }
              //swap
              int temp=arr[minPos];
              arr[minPos]=arr[i];
              arr[i]=temp;
            
        }
    }
    public static void  printArr(int arr[]){
        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]+" ");
        }
        System.out.println();
    }
    public static void main (String args[]){
        int arr[]={2,6,3,7,0};
        selectionsoort(arr);
        printArr(arr);

    }
}

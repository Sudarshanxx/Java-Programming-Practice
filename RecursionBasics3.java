public class RecursionBasics3{
    public static int firstOccurence(int arr[],int key,int i){
        if(i==arr.length){
            return-1;

        }

        if(arr[i]==key){
            return i;

        }
        return firstOccurence(arr,key,i+1);
    }
    public static int LasttOccurence(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        //check with self
        int isFound=LasttOccurence(arr,key,i+1);
        if(isFound==-1 && arr[i]==key){
            return i;
        }
        return isFound;
    }

    
    public static void main(String args[]){
        int arr[]={8,4,3,3,5,4,3,2,5,5};
        System.out.println(firstOccurence(arr,5,0));
        
        System.out.println(LasttOccurence(arr,5,0));
    }
}
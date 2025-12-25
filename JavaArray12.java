import java.util.*;
public class JavaArray12{
    public static boolean apperance(int nums[]){
        int start=0;
        int end=nums.length-1;
        for(int i=0;i<nums.length;i++){
            while(nums[i]==nums.length-1){
                return true;
            }
        }
        return false;
    }
    public static void main(String args[]){
        int nums[]={1,2,3,1};
        apperance(nums);
    }
}
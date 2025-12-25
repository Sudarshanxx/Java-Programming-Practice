public class JavaBitMani2{
    public static void OddorEven(int n){
        int bitMask=1;
        if((n & bitMask)==0){
            System.out.println("Even Number");
        }else{
            System.out.println("Odd Number");
        }
    }
    public static int getIthBit(int n, int i){
        int bitMask=1<<i;
        if((n & bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }
    public static int setIthBit(int n, int i){
        int bitMask=1<<i;
        return n | bitMask;
    }
        public static int clearIthBit(int n, int i){
        int bitMask=~(1<<i);
        return n & bitMask;
    }
    
    public static int updateBit(int i, int n, int newBit){
        /*if(newBit==0){
            return clearIthBit(n,i);
        }else{
            return setIthBit(n,i);
        }
    }*/
    n=clearIthBit(n,i);
    int BitMask=newBit<<i;
    return n | BitMask;
    }

    public static int clearBits(int n , int i){
        int bitMask=(~0)<<i;
        return n & bitMask;
    }
    
    public static void main(String args[]){
        OddorEven (3);
        OddorEven (4);
        System.out.println(getIthBit(10,3));
         System.out.println(setIthBit(10,2));
         System.out.println(clearIthBit(10,1));
        System.out.println(updateBit(10,2,1));
           System.out.println(clearBits(15,2));

    }
}
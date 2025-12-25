public class JavaBitMani3{
    public static int countSetBit(int n){
        int count=0;
        while(n>0){
            if((n & 1)!=0){
                count++;

            }
            n=n>>1;
        }
        return count;
    }
  
  public static int FastExpo(int n, int a){
    int ans=1;
    while(n>0){
        if((n&1)!=0){
            //check for lsb
            ans=ans*a;
        }
        a=a*a;
        n=n>>1;
    }
    return ans;
  }

  public static long moduloFastExpo(int b, int a,int n){
    long ans=1;
    while(b>0){
        if((n&1)!=0){
            //check for lsb
            ans=(ans %n*a %n)%n;
        }
        a=(a %n*a%n)%n;
        b=b>>1;
    }
    return ans;
  }

    public static void main (String args[]){

        System.out.println(countSetBit(15));
        System.out.println(FastExpo(3,5));
        System.out.println(moduloFastExpo(3978432,5,1000000007));

    }
}
public class RecursionBasics{
    public static void printDec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
     
        printDec(n-1);
    }

    public static void printInc(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        printInc(n-1);
        System.out.println(n+ " ");
 

    }  
    public static int fact(int n){
        if(n==0){
            return 1;
        }
        int fnm1=fact(n-1);
        int fn=n*fact(n-1);
        return fn;
    }
    public static int calcSum(int n){
        if(n==1){
            return 1;
        }
        int Snm1=calcSum(n-1);
        int Sn=n+Snm1;
        return Sn;
    }
     public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }
        int Fnm1=fib(n-1);
        int Fnm2=fib(n-2);
        int fn=Fnm1+Fnm2;
        return fn;
    }
    public static int power(int x, int n){
        if(n==0){
            return 1;
        }
       /* int xnm1=power(x,n-1);
        int xn=x*xnm1;
        return xn;*/
        return x*power(x, n-1);
    }
    

     public static void main(String args[]){
        int n=5;
        printDec(n);
        printInc(n);

        System.out.println(fact(n));
        System.out.println(calcSum(n));
        System.out.println(fib(23));
        System.out.println(fib(24));
        System.out.println(fib(25));
        System.out.println(fib(26));

        System.out.println(power(2,10));
       
    }
}
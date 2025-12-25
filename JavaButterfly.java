public class JavaButterfly{
    public static void butterfly_Pattern(int n){
        //outer loop
        //1st half
        for(int i=1; i<=n; i++){
            //Star-->i
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces-->2*n-i
             for(int j=1;j<=2*(n-i);j++){
                
                System.out.print(" ");
            }
            //Star
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //2nd  half
        for(int i=n; i>=1;i--){
              //Star-->i
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces-->2*n-i
             for(int j=1;j<=2*(n-i);j++){
                
                System.out.print(" ");
            }
            //Star
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }
 
        
        

          

    }
    public static void main (String args[]){
        butterfly_Pattern(4);
    }
}
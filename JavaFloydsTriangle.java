public class JavaFloydsTriangle{
    public static void floyds_traingle(int n){
        int counter=1;
        //outer loop
        for(int i=1 ; i<=n;i++){
            //ineer loop
            for(int j=1; j<=i;j++){
                System.out.print(counter+"");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
        floyds_traingle(5);

    }
    
}
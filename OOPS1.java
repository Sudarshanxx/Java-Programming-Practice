public class OOPS1{
    public static void  main(String args[]){
        Pen p1=new Pen();
        p1.setColor("Blue");
        System.out.println(p1.getColor);

        

        p1.setColor("yellow");
        System.out.println(p1.getColor);

    }
}

class Pen{
    private String color;
    private int tip;


    String getColor(){
        return this.color;
    }

    int gettip(){
        return this.tip;
    }
    void setColor(String newColor){
        this.color=newColor;
    }

    void settip(int tip){
        this.tip=tip;
    }

}
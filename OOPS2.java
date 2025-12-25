public class OOPS2{
    public static void main(String args[]){
        //Student s1=new Student("okkk");
        
        //System.out.println(s1.name);

        Student s1=new Student();
        Student s2=new Student("okkk");
        Student s3=new Student(123);
       // ye line error dengi Student s4=new Student("amna",333);
         s1.name="shradhha";
         s1.roll=222;
         s1.password="55";
         s1.marks[0]=88;
         s1.marks[1]=55;
         s1.marks[2]=65;

         

    }
}

class Student{
    String name;
     int roll;
     
    /* Student(String name){
        this.name=name;
     }*/

     Student(){//non parametrized
        System.out.println("ji Sir");
     }

     //constructors
     Student(String name){//parametarized constuctor
        this.name=name;
     }

     Student(int roll){
        this.roll=roll;
     }

     String password;
     int marks[];
     //copy constructor

     Student (Student s1){
        marks=new int[3];
        this.name=s1.name;
        this.roll=s1.roll;
        this.marks=s1..marks;
     }

}
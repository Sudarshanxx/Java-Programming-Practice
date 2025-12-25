public class OOPS3{
    public static void main(String args[]){
        Student s1=new Student();
;
        s1.name="Shradha";
        s1.roll=555;
        s1.password="nnn";
        s1.marks[0]=66;
        s1.marks[1]=100;
        s1.marks[2]=55;

        Student s2=new Student(s1);
         s2.password="xyz";
         s1.marks[2]=100;
         for(int i=0; i<3; i++){
            System.out.println(s2.marks[i]);
         }

   


    }
}

class Student{
    String name;
    String password;
    int marks[];
    int roll;

    //Copy constructor

    Student (Student s1){
        marks=new int[3];
        this.name=s1.name;
        this.roll=s1.roll;
        this.marks=s1.marks;

    }

}
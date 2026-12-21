package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._020_Show_Constructor_Use_In_Student_Class;

class Student{
    String name;
    int age;

    // non-parameterized constructor
    Student(){
        super();
    }

    // parameterized constructor
    Student(String name,int age){
        super();
        this.name=name;
        this.age=age;
    }
}

public class aum {
    public static void main(String[] args) {
        Student s1=new Student("kavita",23); // no error beacuse ek parameterized constructor banaye hai hum

        Student s2=new Student(); // no error beacuse ek non-parameterized constructor bhi banaye hai hum

    }
}

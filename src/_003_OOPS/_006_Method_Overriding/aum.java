package _003_OOPS._006_Method_Overriding;

class Teacher{
    void makeTool(){
        System.out.println("maked a basic tool for making a kind of application");
    }
}

class Student extends Teacher{
    @Override
    void makeTool(){
        System.out.println("maked that tool more advance and for many applications");
    }
}

public class aum {
    public static void main(String[] args) {
        Teacher t=new Teacher();
        Student s=new Student();

        t.makeTool();
        s.makeTool();
    }
}

package _002_LANG_FUNDAMENTALS._006_LANG_FUNDAMENTAL_CLASS_6._003_Static_Variable;
import java.util.*;

class student{
    String name;
    int age;
    static String colgName="IIT Bombay"; // static variable isko yaha par bhi initialize kar sakte hai
    static int ground; // static variable chaho to yaha par mat initialize karo
    static String uniform; // isko hum static block mein initialize karege

    student(String name,int age){
        this.name=name;
        this.age=age;
    }

    // static block jisme bas initialize karna (declare nahi, declare+initialise nahi) only initialize
    static{
        uniform="grey uniform";
    }
}

public class aum {
    public static void main(String[] args) {

        System.out.println("student.colgName = "+student.colgName);

        System.out.println("student.uniform = "+student.uniform);

        student.ground=3;
        System.out.println("student.ground = "+student.ground);

    }
}

package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._021_Constructor_Overload;

class student{
    String name;
    int age;
    boolean isAdult;
    char grade;

    // default constructor
    student(){
        super();
    }

    // parameterized constructor 1
    student(String name){
        super();
        this.name=name;
    }

    // parameterized constructor 2
    student(String name,int age){
        super();
        this.name=name;
        this.age=age;
    }

    // parameterized constructor 3
    student(String name,int age,boolean isAdult){
        super();
        this.name=name;
        this.age=age;
        this.isAdult=isAdult;
    }

    // parameterized constructor 4
    student(String name,int age,boolean isAdult,char grade){
        super();
        this.name=name;
        this.age=age;
        this.isAdult=isAdult;
        this.grade=grade;
    }
}

public class aum1 {
    public static void main(String[] args) {

        // default constructor ko call laga
        student s1=new student();
        System.out.println("s1 ka name = "+s1.name);
        System.out.println("s1 ka age = "+s1.age);
        System.out.println("s1 ka isAdult = "+s1.isAdult);
        System.out.println("s1 ka grade = "+s1.grade);

        System.out.println("-------------------------------");

        // parameterized constructor 1 ko call laga
        student s2=new student("anu");
        System.out.println("s2 ka name = "+s2.name);
        System.out.println("s2 ka age = "+s2.age);
        System.out.println("s2 ka isAdult = "+s2.isAdult);
        System.out.println("s2 ka grade = "+s2.grade);

        System.out.println("-------------------------------");

        // parameterized constructor 2 ko call laga
        student s3=new student("anu",24);
        System.out.println("s3 ka name = "+s3.name);
        System.out.println("s3 ka age = "+s3.age);
        System.out.println("s3 ka isAdult = "+s3.isAdult);
        System.out.println("s3 ka grade = "+s3.grade);

        System.out.println("-------------------------------");


        // parameterized constructor 3 ko call laga
        student s4=new student("anu",24,true);
        System.out.println("s4 ka name = "+s4.name);
        System.out.println("s4 ka age = "+s4.age);
        System.out.println("s4 ka isAdult = "+s4.isAdult);
        System.out.println("s4 ka grade = "+s4.grade);

        System.out.println("-------------------------------");

        // parameterized constructor 4 ko call laga
        student s5=new student("anu",24,true,'A');
        System.out.println("s5 ka name = "+s5.name);
        System.out.println("s5 ka age = "+s5.age);
        System.out.println("s5 ka isAdult = "+s5.isAdult);
        System.out.println("s5 ka grade = "+s5.grade);

    }
}

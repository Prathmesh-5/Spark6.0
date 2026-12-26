package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._026_Show_Inheritance_Example_Of_Employee;

class Employee{  // PARENT
    String name;
    int id;
    double salary;

    Employee(String name,int id,double salary){
        super();
        this.name=name;
        this.id=id;
        this.salary=salary;
    }

    void working(){
        System.out.println("this employee is working");
    }
}

class developer extends Employee{  // CHILD-1
    String software;

    developer(String name,int id,double salary,String software){
        super(name,id,salary);
        this.software=software;
    }

    void develop(){
        System.out.println("developting software");
    }
}

class tester extends Employee{  // CHILD-2
    String toolUsed;

    tester(String name,int id,double salary,String toolUsed){
        super(name,id,salary);
        this.toolUsed=toolUsed;
    }

    void test(){
        System.out.println("tester is testing the site");
    }
}

public class aum {
    public static void main(String[] args) {

        Employee e=new Employee("anu",15,976280.34);
        developer d=new developer("Raj",14,987654.56,"Intellij Idea");
        tester t=new tester("Prathmesh",16,6743628.780,"Malteago");

        System.out.println("employee name = "+e.name); // anu
        System.out.println("employee id = "+e.id); // 15
        System.out.println("employee salary = "+e.salary+"\n"); // 976280.34

        System.out.println("developer name = "+d.name);
        System.out.println("developer id = "+d.id);
        System.out.println("developer salary = "+d.salary);
        System.out.println("developer software = "+d.software);
        d.develop();
        System.out.println();

        System.out.println("tester name = "+t.name);
        System.out.println("tester id = "+t.id);
        System.out.println("tester salary = "+t.salary);
        System.out.println("tester toolUsed = "+t.toolUsed);
        t.test();

    }
}

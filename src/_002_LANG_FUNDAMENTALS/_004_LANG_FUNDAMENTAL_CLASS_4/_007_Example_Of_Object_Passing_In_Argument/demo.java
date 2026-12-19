package _002_LANG_FUNDAMENTALS._004_LANG_FUNDAMENTAL_CLASS_4._007_Example_Of_Object_Passing_In_Argument;

class printerMachine{
    int numOfPage;

    void print(student std){
        System.out.println(std.name+" whose age is "+std.age+" and whose roll number is "+std.roll+" is printing the printer and total "+numOfPage+" page print kar raha hai !");
    }
}

public class demo {
    public static void main(String[] args) {
        student s1=new student();
        s1.name="tux";s1.age=20;s1.roll=37;

        printerMachine pm=new printerMachine();
        pm.numOfPage=80;

        pm.print(s1);

    }
}

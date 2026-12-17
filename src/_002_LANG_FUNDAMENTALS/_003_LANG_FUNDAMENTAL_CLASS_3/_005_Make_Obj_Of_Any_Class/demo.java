package _002_LANG_FUNDAMENTALS._003_LANG_FUNDAMENTAL_CLASS_3._005_Make_Obj_Of_Any_Class;

public class demo {
    public static void main(String[] args) {

        // making object of Car lets say its object name is c1
        Car c1=new Car();

        c1.carName="nonito";
        c1.driving();
        System.out.println("car name = "+c1.carName);
    }
}

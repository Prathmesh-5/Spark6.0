package _002_LANG_FUNDAMENTALS._006_LANG_FUNDAMENTAL_CLASS_6._008_Write_Abstract_Class_for_Car;

abstract class Car{

    abstract void brake(); // abstarct method (only declare)
    abstract void acceleration(); // abstract method (only declare)

    void journey(){ // normal method
        System.out.println("long drive");
    }
}

class BMW extends Car{
    @Override
    void brake(){ // yaha humne define kar diya
        System.out.println("this break is for BMW");
    }

    @Override
    void acceleration(){  // yaha humne define kar diya
        System.out.println("acceleration for BMW");
    }
}

class Audi extends Car{
    @Override
    void brake(){ // yaha humne define kar diya
        System.out.println("this break is for Audi");
    }

    @Override
    void acceleration(){  // yaha humne define kar diya
        System.out.println("acceleration for Audi");
    }
}

public class aum {
    public static void main(String[] args) {

        BMW b1=new BMW();
        b1.brake();
        b1.acceleration();
        b1.journey();

        System.out.println();

        Audi ad1=new Audi();
        ad1.brake();
        ad1.acceleration();
        ad1.journey();
    }
}

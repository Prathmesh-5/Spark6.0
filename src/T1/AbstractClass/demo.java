package T1.AbstractClass;

abstract class Car{
    void start(){
        System.out.println("car is starting");
    }

    abstract void accelerate();
}

class BMW extends Car{
    @Override
    void accelerate(){
        System.out.println("BMW is accelerating");
    }
}

public class demo {
    public static void main(String[] args) {

    }
}

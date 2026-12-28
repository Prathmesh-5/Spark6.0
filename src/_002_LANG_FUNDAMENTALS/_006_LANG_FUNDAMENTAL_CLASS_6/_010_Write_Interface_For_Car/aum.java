package _002_LANG_FUNDAMENTALS._006_LANG_FUNDAMENTAL_CLASS_6._010_Write_Interface_For_Car;

interface Car{
    int wheel=4; // JVM read as -> "public static final int wheel = 4;"
    public static final String name="luxury";
    // ye jo uper dono interface variables hai ab inko koi bhi change nahi kar sakta

    // compulsary to have all of the methods are abstarct methods

    void brake(); // JVM read as "public abstract void brake();"
    abstract void accelerate(); // JVM read as "public abstract void accelerate();"
    public abstract void gear(); // JVM read as "public abstract void gear();"
}

class BMW implements Car{

    public void brake(){
        System.out.println("brake for BMW");
    }

    public void accelerate(){
        System.out.println("accelerate for BMW");
    }

    public void gear(){
        System.out.println("gear for BMW");
    }
}

class Audi implements Car{

    public void brake(){
        System.out.println("brake for Audi");
    }

    public void accelerate(){
        System.out.println("accelerate for Audi");
    }

    public void gear(){
        System.out.println("gear for Audi");
    }
}

public class aum {
    public static void main(String[] args) {

        System.out.println("Car wheel = "+Car.wheel);
        System.out.println("Car name = "+Car.name);

        System.out.println();

        BMW b=new BMW();
        b.brake();
        b.accelerate();
        b.gear();

        System.out.println();

        Audi ad=new Audi();
        ad.brake();
        ad.accelerate();
        ad.gear();

    }
}

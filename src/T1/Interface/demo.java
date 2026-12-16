package T1.Interface;

interface Car{
    int wheel=4; // public static final int wheel=4;

    void A();
    void B();
}

class BMW implements Car{
    @Override
    public void A(){
        System.out.println("bmw A");
    }
    @Override
    public void B(){
        System.out.println("bmw is B");
    }
}

public class demo {
    public static void main(String[] args) {
        BMW b1=new BMW();
        b1.A();
        b1.B();
    }
}

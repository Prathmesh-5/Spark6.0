package _002_LANG_FUNDAMENTALS._004_LANG_FUNDAMENTAL_CLASS_4._003_Function_Example;

public class demo {
    void add2Num(int a,int b){
        System.out.println("addition result = "+(a+b));
    }

    public static void main(String[] args) {
        demo d=new demo();
        d.add2Num(6,9);
    }
}

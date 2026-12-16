package _002_LANG_FUNDAMENTALS._002_LANG_FUNDAMENTAL_CLASS_2._002_Check_Adult_Or_Minor_By_Using_Ternary_Operator;

public class demo {
    public static void main(String[] args) {
        int age=20;
        String res=(age>=18)?("adult"):("minor");

        System.out.println("result = "+res);
    }
}

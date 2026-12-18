package _002_LANG_FUNDAMENTALS._004_LANG_FUNDAMENTAL_CLASS_4._004_Add_Function_With_Return_Type_Int;

public class demo {
    int add(int a,int b){
        return a+b;
    }

    public static void main(String[] args) {
        demo d=new demo();
        int res=d.add(2,3);
        System.out.println("result = "+res);
    }
}

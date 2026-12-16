package _002_LANG_FUNDAMENTALS._001_LANG_FUNDAMENTAL_CLASS_1._008_Eg_Of_DataType;

public class demo {
    public static void main(String[] args) {

        // boolean data type
        boolean isMature=true;
        boolean isKid=false;
        System.out.println("is it mature = "+isMature);
        System.out.println("is it kid = "+isKid);

        // character data type
        char x='A';
        char y=76;
        char z='9';
        System.out.println("x = "+x);
        System.out.println("y = "+y);
        System.out.println("z = "+z);

        // integer data type
        byte a=83;
        short b=321;
        int c=23523; // default in java
        long d=523763; // its data type is int not long because tum L nahi lagaye ho (bydefault int)
        long e=3254634L; // correct
        System.out.println("a = "+a);
        System.out.println("b = "+b);
        System.out.println("c = "+c);
        System.out.println("d = "+d);
        System.out.println("e = "+e);

        // floating data type
        float m=45.82f;
        double n=236.23;
        System.out.println("m = "+m);
        System.out.println("n = "+n);

        // String data type
        String name="raj";
        System.out.println("name = "+name);

    }
}

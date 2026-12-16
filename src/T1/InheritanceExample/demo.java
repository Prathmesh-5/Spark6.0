package T1.InheritanceExample;

class Animal{ // parent
    String name;
    int age;

    void sleep(){
        System.out.println("animal is sleeping");
    }

}

class Dog extends Animal{ // child 1

    @Override
    void sleep() {
        System.out.println("dog is sleeping");
    }

    void bark(){
        System.out.println("dog is barking");
    }
}

class Lion extends Animal{ //class 2

}


public class demo {
    public static void main(String[] args) {
        Dog d1=new Dog();
        d1.sleep();
        d1.bark();

        Lion l1=new Lion();
        l1.sleep();
    }
}

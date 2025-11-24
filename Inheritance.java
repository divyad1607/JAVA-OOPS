class Animal {
    void eat(){
        System.out.println("I can eat");
    }
}

class Dog extends Animal {
    void bark(){
        System.out.println("I can bark");
    }
}

public class Inheritance {
    public static void main(String[] args){
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}

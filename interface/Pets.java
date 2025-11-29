interface Innerpets {
     void Eat();
     void Walk();
}

class Dog implements Innerpets{
    public void Eat() {
        System.out.println("eat the padigry");
    }

    public void Walk(){
        System.out.println("on the streets");
    }
}

class Cat implements Innerpets{
    public void Eat(){
        System.out.println("eat fist");
    }

    public void Walk(){
        System.out.println(
            "in the home"
        );
    }
}

public class Pets {
    public static void main(String[] args) {
        Innerpets n = new Dog();
        Innerpets m = new Cat();

        n.Eat();
        n.Walk();
        m.Eat();
        m.Walk();
    
    }
    
}

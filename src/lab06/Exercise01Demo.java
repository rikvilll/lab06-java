package lab06;

interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("Duck flying");
    }

    @Override
    public void swim() {
        System.out.println("Duck swimming");
    }
}

class Eagle implements Flyable {
    @Override
    public void fly() {
        System.out.println("Eagle flying");
    }
}

public class Exercise01Demo {
    public static void main(String[] args) {
        Duck duck = new Duck();
        Eagle eagle = new Eagle();

        duck.fly();
        duck.swim();
        eagle.fly();
    }
}
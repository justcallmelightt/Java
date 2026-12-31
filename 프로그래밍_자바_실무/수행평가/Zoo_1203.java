package Zoo_1203;

class Animal {
    private String name;    // 이름

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void sound() {
        System.out.println(name + " : 동물 소리");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);    // 부모 생성자로 초기화
    }

    @Override
    public void sound() {
        System.out.println(getName() + " : 멍멍!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);    // 부모 생성자로 초기화
    }

    @Override
    public void sound() {
        System.out.println(getName() + " : 야옹!");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[5];
        animals[0] = new Dog("바둑이");
        animals[1] = new Cat("나비");
        animals[2] = new Dog("누렁이");
        animals[3] = new Dog("흰둥이");
        animals[4] = new Cat("노랑이");

        System.out.println("<<동물 소리>>");
        for (int i = 0; i < animals.length; i++) {
            animals[i].sound();
        }
    }
}

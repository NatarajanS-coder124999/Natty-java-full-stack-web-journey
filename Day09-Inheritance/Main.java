class Animal {
  void sound() {
    System.out.println("Animal makes sound");
  }
}

class Dog extends Animal {
  // Overriding - Same method, new behaviour
  void sound() {
    System.out.println("Dog barks - Bow Bow!");
  }
}

class Cat extends Animal {
  void sound() {
    System.out.println("Cat meows - Meow!");
  }
}

public class Main {
  public static void main(String[] args) {
    Dog d = new Dog();
    Cat c = new Cat();

    d.sound();
    c.sound();
    System.out.println("Day 9 Done!");
  }
}

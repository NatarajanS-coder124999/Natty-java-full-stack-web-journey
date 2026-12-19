class Student {
  String name;
  int marks;

  // Constructor - runs when object is created
  Student(String n, int m) {
    name = n;
    marks = m;
  }

  void display() {
    System.out.println("Name: " + name + ", Marks: " + marks);
  }
}

public class Main {
  public static void main(String[] args) {
    Student s1 = new Student("Natarajan", 90);
    Student s2 = new Student("Arjun", 85);

    s1.display();
    s2.display();
    System.out.println("Day 8 Done!");
  }
}

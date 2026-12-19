public class Main {
  public static void main(String[] args) {
    int[] marks = {90, 85, 78};

    try {
      System.out.println("Trying to access marks[5]...");
      System.out.println(marks[5]);
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("Error Caught: Index 5 does not exist!");
    } finally {
      System.out.println("Finally always runs!");
    }

    System.out.println("Program did NOT crash!");
    System.out.println("Day 11 Done!");
  }
}

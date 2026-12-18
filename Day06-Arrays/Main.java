public class Main {
  public static void main(String[] args) {
    int[] marks = {90, 85, 78, 92, 88};

    System.out.println("Total students: " + marks.length);
    System.out.println("First marks: " + marks[0]);
    System.out.println("Last marks: " + marks[4]);

    int sum = 0;
    for(int i = 0; i < marks.length; i++) {
      sum = sum + marks[i];
    }
    System.out.println("Total: " + sum);
    System.out.println("Day 6 Done!");
  }
}

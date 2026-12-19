public class Main {
  public static void main(String[] args) {
    String name = "Natarajan";

    System.out.println("Length: " + name.length());
    System.out.println("First letter: " + name.charAt(0));
    System.out.println("Upper: " + name.toUpperCase());
    System.out.println("First 4 letters: " + name.substring(0, 4));
    System.out.println("Contains 'tara': " + name.contains("tara"));

    String rev = new StringBuilder(name).reverse().toString();
    System.out.println("Reverse: " + rev);
    System.out.println("Day 7 Done!");
  }
}

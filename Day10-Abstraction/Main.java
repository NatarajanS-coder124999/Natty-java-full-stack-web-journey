interface Payment {
  void pay(int amount);
}

class UPI implements Payment {
  public void pay(int amount) {
    System.out.println("Paid " + amount + " via UPI");
  }
}

class Card implements Payment {
  public void pay(int amount) {
    System.out.println("Paid " + amount + " via Card");
  }
}

public class Main {
  public static void main(String[] args) {
    Payment p1 = new UPI();
    Payment p2 = new Card();

    p1.pay(500);
    p2.pay(1000);
    System.out.println("Day 10 Done!");
  }
}

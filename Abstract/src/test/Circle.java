package test;

public class Circle extends Shape {

   private int radius; // 반지름

   public Circle(int radius) {
      super("원");
      this.radius = radius;
   }

   @Override
   public double calculateArea() {
      return radius * radius * 3.14;
   }

   @Override
   public double calculateRound() {
      return radius * 3.14 * 2;
   }

//   @Override
//   public void printAandR() {
//      System.out.println("원 넓이 " + calculateArea() + " 둘레 " + calculateRound());
//   }
}

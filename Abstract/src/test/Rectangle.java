package test;

public class Rectangle extends Shape {

   private int width;
   private int height;

   public Rectangle(int width, int height) {
      super("사각형");
      this.width = width;
      this.height = height;
   }

   @Override
   public double calculateArea() {
      return width * height;
   }

   @Override
   public double calculateRound() {
      return (width + height) * 2.0;
   }

//   @Override
//   public void printAandR() {
//      System.out.println("사각형 넓이 " + calculateArea() + " 둘레 " + calculateRound());
//   }

}

package test.test02;

public class Rectangle extends Shape {

   private int num1;
   private int num2;

   public Rectangle(int num1, int num2) {
      super("사각형");
      this.num1 = num1;
      this.num2 = num2;
   }

   @Override
   public double calculateArea() {
      return num1 * num2;
   }

//   @Override
//   public void printf() {
//      System.out.println("사각형의 넓이는 " + calculateArea() + "cm^2입니다.");
//   }
}

package test.test02;

public class Triangle extends Shape {

   private int width; // 밑변
   private int height; // 높이

   public Triangle(int width, int height) {
      super("삼각형");
      this.width = width;
      this.height = height;
   }

   @Override
   public double calculateArea() {
      return width * height / 2.0;
   }

//   @Override
//   public void printf() {
//      System.out.println("삼각형의 넓이는 " + calculateArea() + "cm^2입니다.");
//   }
}

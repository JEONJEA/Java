package test.test02;

public class Circle extends Shape {

   private int radius;
   

   public Circle(int radius) {
      // super(); new Shape();
      super("원"); // 부모 클래스 가장 위에 선언
      this.radius = radius;
   }

   @Override
   public double calculateArea() {
      return radius * radius * 3.14;
   }

//   @Override
//   public void printf() {
//      System.out.println("원의 넓이는 " + calculateArea() + "cm^2입니다.");
//   }
}

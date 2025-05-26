package test.test02;

public class Test02 {
   public static void main(String[] args) {
      Shape[] shape = new Shape[3];

      // upcasting
      shape[0] = new Triangle(8, 10); // 삼각형
      shape[1] = new Rectangle(7, 13); // 사각형
      shape[2] = new Circle(12); // 원

      for (int i = 0; i < shape.length; i++) {
         shape[i].printf();
      }

   }
}

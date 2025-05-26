package test.test01;

public class Circle {
   private int radius;
   
   public Circle(int radius) {
      this.radius = radius;
   }
   
   
   public double calculateArea() {
      double area = radius * radius * 3.14;
      
      return area;
   }
   public double calculateRound() {
      double area = radius * 2 * 3.14;
      
      return area;
   }
   public double calculateArea(int count) {
      double area = radius * radius * 3.14 * count;
      
      return area;
   }
   
}

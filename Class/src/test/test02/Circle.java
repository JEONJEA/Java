package test.test02;

public class Circle {
   int radius;
   
   Circle(int radius) {
      this.radius = radius;
   }
   
   
   double calculateArea() {
      double area = radius * radius * 3.14;
      
      return area;
   }
   double calculateRound() {
      double area = radius * 2 * 3.14;
      
      return area;
   }
   double calculateArea(int count) {
      double area = radius * radius * 3.14 * count;
      
      return area;
   }
   
}

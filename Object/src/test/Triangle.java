package test;

public class Triangle {
   
   private int base;
   private int height;
   
   public Triangle(int base, int height) {
      this.base = base;
      this.height = height;
   }
   
   public double calculateArea() {
      double sum = base * height / 2.0;
      
      return sum;
   }
   
   @Override
   public String toString() {
      double sum = base * height / 2.0;
      
      return "밑변 : " + base + " 높이 : " + height + " 넓이 : " + calculateArea();
   }
}

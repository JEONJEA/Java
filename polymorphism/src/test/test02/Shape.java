package test.test02;

public class Shape {
   
   // 도형의 이름
   private String name;
   
   public Shape(String name) {
      this.name = name;
   }
   
   // 부모 클래스가 상속
   public double calculateArea() {
      return 0;
   }

   public void printf() {
      System.out.println(name + "의 넓이는 " + calculateArea() + "cm^2 입니다.");
   }
}

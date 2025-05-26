package test;

public abstract class Shape {

   private String name;

   public Shape(String name) {
      this.name = name;
   }

   // 넓이
   public abstract double calculateArea();

   // 둘레
   public abstract double calculateRound();

   // 출력문
   public void printAandR() {
      System.out.println(name + " 넓이 : " + calculateArea() + ", 둘레 : " + calculateRound());
   }
   
   

}

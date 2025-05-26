package test.test01;

public class Test01 {

   public static void main(String[] args) {

      Circle circle = new Circle(8);

      System.out.println("원의 넓이 : " + circle.calculateArea());
      System.out.println("원의 둘레 : " + circle.calculateRound());
      System.out.println("원 25개의 넓이 : " + circle.calculateArea(25));
      System.out.println();
      
      Goods goods = new Goods("새우깡", 1300, "20241113");

      goods.printInfo();
      
      if(goods.TF("2024-08-20")) {
         System.out.println("판매 가능 상품");
      }
      else
         System.out.println("판매 불가능 상품");
      
   }

}

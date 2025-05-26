package test.test02;

public class Test01 {

   public static void main(String[] args) {

      Circle circle = new Circle(8);
//
//      circle.radius = 8;

//      원의 넓이 : 200.96
//      원의 둘레 : 50.24
//      원 25개 넓이 : 5024.0

      System.out.println("원의 넓이 : " + circle.calculateArea());

      System.out.println("원의 둘레 : " + circle.calculateRound());

      System.out.println("원의 넓이 : " + circle.calculateArea(25));
      System.out.println();
//      이름 : 새우깡
//      가격 : 1300 
//      유통기한 : 2021-03-02 
//
//      제품 5개의 가격 : 6500
//      제품 13개의 가격 : 16900
//      판매 가능 상품

      Goods goods = new Goods();
      goods.name = "새우깡";
      goods.price = 1300;
      goods.expiration = "2024-08-16";

      goods.printInfo();
      System.out.println();

      int price = goods.calculatePrice(5);
      System.out.println("제품 5개의 가격 : " + price);
      System.out.println("제품 13개의 가격 : " + goods.calculatePrice(13));

      
      if(goods.availableSale("2024-07-15")) {
         System.out.println("판매 가능 상품");
      }
      else {
         System.out.println("판매 불가능 상품");
      }
      
      
      
      
      
   }

}

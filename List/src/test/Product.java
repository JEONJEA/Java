package test;

public class Product {
//   제품명 : 새우깡  가격 : 1200 재고 : 150
//   제품명 : 육개장  가격 : 850 재고 : 30
//   제품명 : 신라면  가격 : 800 재고 : 15
//   제품명 : 천마표팝콘  가격 : 1500 재고 : 0

   // 제품명, 가격, 재고
   private String name;
   private int price;
   private int stock;

   public Product(String name, int price, int stock) {
      this.name = name;
      this.price = price;
      this.stock = stock;
   }

   public String getName() {
      return name;
   }

   public int getPrice() {
      return price;
   }

   public int getStock() {
      return stock;
   }

   public void setStock(int stock) {
      this.stock = stock;
   }

   @Override
   public String toString() {

      return "(제품명 : " + name + " 가격 : " + price + " 재고 : " + stock + ")";
   }

}

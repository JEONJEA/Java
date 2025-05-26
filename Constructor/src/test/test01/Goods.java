package test.test01;

public class Goods {

   private String name;
   private int price;
   private String expiration;
   
   public Goods(String name, int price, String expiration) {
      this.name = name;
      this.price = price;
      this.expiration = expiration;
   }
   
   public int calculatePrice(int count) {
      
      return price * count;
   }
   
   public void printInfo() {
      System.out.println("이름 : " + name);
      System.out.println("가격 : " + price);
      System.out.println("유통기한 : " + expiration);
   }
   
   public boolean TF(String date) {
      String date1 = expiration.replace("-","");
      String date2 = date.replace("-", "");

      int date11 = Integer.parseInt(date1);
      int date22 = Integer.parseInt(date2);
      
      if(date11 >= date22) {
         return true;
      }
      else {
         return false;
      }
      
      
   }
   
   
   
}

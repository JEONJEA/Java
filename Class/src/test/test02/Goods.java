package test.test02;

public class Goods {

   // 이름, 가격, 유통기한
   String name;
   int price;
   String expiration;

   // 객체 정보를 출력하는 기능
   void printInfo() {
      System.out.println("이름 : " + name);
      System.out.println("가격 : " + price);
      System.out.println("유통기한 : " + expiration);
   }

   // 개수에 따른 가격 계산 기능
   int calculatePrice(int count) {

      return price * count;
   }

   // 판매 가능 여부 판별 기능
   boolean availableSale(String target) {
      
      // .compareTo() 리턴값
      // 크다 : 1 (양수)
      // 작다 : -1 (음수)
      // 같다 : 0 
      if(target.compareTo(expiration) <= 0) {
         return true;
      }
      else 
         return false;
      
      
      
      // 전체를 숫자로 변환하여 비교
//      String date = target.replace("-", "");
//      //20240715
//      int dateInteger = Integer.parseInt(date);
//      
//      String exDate = expiration.replace("-", "");
//      int exDateInteger = Integer.parseInt(exDate);
//      
//      if(exDateInteger >= dateInteger) {
//         return true;
//      }
//      else { 
//         return false;
//      }
      
      
//      String[] exDate = expiration.split("-");
//      String[] date = target.split("-");
//
//      int exYear = Integer.parseInt(exDate[0]);
//      int exMonth = Integer.parseInt(exDate[1]);
//      int exDay = Integer.parseInt(exDate[2]);
//
//      int year = Integer.parseInt(date[0]);
//      int month = Integer.parseInt(date[1]);
//      int day = Integer.parseInt(date[2]);
//
//      if (exYear > year) {
//         return true;
//      } 
//      else if (exYear == year && exMonth > month) {
//         return true;
//      } 
//      else if (exYear == year && exMonth == month && exDay >= day) {
//         return true;
//      } 
//      else
//         return false;

   }

}

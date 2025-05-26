package ex;

public class Ex01 {

   public static void main(String[] args) {

      String text = null;

      // NullPointerException : NPE
//      if (text != null) {
//         text.length();
//      }

      int[] numbers = { 10, 20, 30 };

      try {
//         text.length();

         System.out.println(numbers[4]);
      }
      catch (NullPointerException e) {
         System.out.println("null인데 메소드 호출했네");
      }
      catch (ArrayIndexOutOfBoundsException e) {
         System.out.println("index 범위가 잘못 되었네");
      }
      
      
      // 일정시간동안 코드 수행을 멈춘다.
      // 인자 : milli second 단위의 시간, 1 / 1000 초
      try {
         Thread.sleep(3000); // 3초간 멈춤
      }
      catch (InterruptedException e) {
         // 
         System.out.println("sleep 실패");
      } 
      
      try {
         printNumber(25);
      }
      catch (Exception e) {
         System.out.println("잘못된 사용");
      }
      
      System.out.println("끝");
      
   }

   // 1부터 10 사이 중에 하나의 수를 전달 받고 출력하는 함수
   public static void printNumber(int number) throws Exception {
      
      if(number < 1 || number > 10) {
         // 예외 사항
         // 예외 발생 (Exception)
         throw new Exception();
      }
      
      System.out.println(number);
   }
   
   
}

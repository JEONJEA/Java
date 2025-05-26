package ex;

public class Ex01 {

   public static void main(String[] args) {
      // 함수 개념

      
      // 반올림 : Math.round()
      long number = Math.round(3.52); // round()는 long 타입 변수에 값 전달
      System.out.println(number);

      System.out.println(Math.round(5.7));

      
      // 큰 값 구하기 : Math.max()
      int number1 = 20;
      int number2 = 50;
      // 둘 중 어느 것이 큰지 알려줌
      // 쉼표로 구분
      System.out.println(Math.max(35, 25));
      System.out.println(Math.max(number1, number2));
      
      
      // 제곱근 구하기 : Math.sqrt()
      double sqrt = Math.sqrt(52);
      System.out.println(sqrt);
   }

}

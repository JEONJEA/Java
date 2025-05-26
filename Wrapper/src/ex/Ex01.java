package ex;

public class Ex01 {

   public static void main(String[] args) {

      // 기본 자료형(primitive type)
      int number = 10;

      // 기본 자료형 데이터를 객체로 다루어야 할 때
      // 래퍼클래스(Wrapper Class)
      // 래퍼클래스 메모리 풀(Wrapper Class Memory pool)
      Integer number1 = 10;
      Integer number2 = 10;

      if (number1 == number2)
         System.out.println("두 변수는 같은 객체이다");
      
      // deprecated - 이제 쓰이지 않는 문법
      Integer number3 = new Integer(10);

      if (number1 == number3) // 안 나옴
         System.out.println("같다1111");

      
      if(number1.equals(number3)) {
         System.out.println("가ㅏㅌ같다다22222");
      }
      
      
      int number4 = 10;
//      Integer number3 = new Integer(10);
      
      if(number4 == number3)
         System.out.println("같강ㅌㅌ다다다다33333");
      
      
      int number5 = number3;
      System.out.println(number5);
      
      
   }

}

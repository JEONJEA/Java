package test;

import java.util.Scanner;

public class Test02 {

   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);

      // 1
      System.out.print("수를 입력 : ");
      int num = scan.nextInt();

      System.out.println(hapgu(num));

      // 2
      System.out.print("수를 입력 : ");
      int number = scan.nextInt();

//      System.out.println(primepandok(number));
      
      // 수업
//      boolean isPrimeNumber = isPrimeNumber(number);
//      System.out.println(isPrimeNumber);
      
      if(isPrimeNumber(number)) {
         System.out.println("소수이다");
      }
      else {
         System.out.println("소수가 아니다");
      }
   }

//   1. 합 구하기
//   수를 입력 받아서 1에서 부터 그 수 까지의 합을 구하는 함수를 만드세요.
//   단, 합이 100이 넘으면 합을 중단하고 그 때 까지의 합을 리턴하세요.
//   입력 예시
//
//   수를 입력하세요 : 85
//   출력 예시
//
//   105
   public static int hapgu(int num) {
      int sum = 0;

      for (int i = 1; i <= num; i++) {
         sum += i;
         if (sum > 100) {
            break;
         }
      }
      return sum;

   }

//   2. 소수(prime) 판별
//   소수: 1과 자기자신 이외에 나누어 떨어지지 않는 수이다.
//
//   수를 입력 받고 그 수가 소수(prime)인지 아닌지 리턴하는 함수를 만들고 호출하세요.
//   소수이면 true, 소수가 아니면 false를 리턴
//   단, 입력하는 수는 2 이상
//   입력 예시
//
//   수를 입력하세요 : 22
//   출력 예시
//
//   false
//   
//   public static boolean primepandok(int number) {
//      boolean tf = true;
//      
//      for(int i = 2; i <= number / 2; i++) {
//         if(number % i == 0) {
//            tf = false;
//            break;
//         }
//      }
//      
//      return tf;
//   }
   // 수업
   public static boolean isPrimeNumber(int number) {

      for (int i = 2; i <= Math.sqrt(number); i++) { // 제곱근까지만 확인하면 효율적
         if (number % i == 0) {
            return false;
         }
      }
      return true;
   }

}

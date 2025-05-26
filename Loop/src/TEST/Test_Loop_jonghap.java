package TEST;

import java.util.Scanner;

public class Test_Loop_jonghap {

   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
//      1. 합 구하기
//      수를 입력 받아서 1부터 입력 받은 수까지의 합을 출력하세요.
//      입력 예시
//
//      수를 입력 하세요 : 45
//      출력 예시
//
//      합 : 1035
//      int sum = 0;
//      
//      System.out.print("수를 입력 : ");
//      int num = scan.nextInt();
//      
//      for(int i = 1; i <= num; i++) {
//         sum += i;
//      }
//      
//      System.out.print("합 : " + sum);
//      System.out.println();
//      
////      2. 합과 평균 구하기
////      반복문으로 5개의 수를 입력 받아서 총합과 평균을 출력하세요.
////      입력 예시
////
////      1 번째 수를 입력 하세요 : 
////      3
////      2 번째 수를 입력 하세요 : 
////      59
////      3 번째 수를 입력 하세요 : 
////      43
////      4 번째 수를 입력 하세요 : 
////      20
////      5 번째 수를 입력 하세요 : 
////      659
////      출력 예시
////
////      총합 : 784 평균 : 156.8
//      double hap = 0;
//      
//      for(int i = 1; i <= 5; i++) {
//         System.out.print(i + " 번째 수를 입력 : ");
//         int num1 = scan.nextInt();
//         
//         hap += num1;
//      }
//      System.out.println("총합 : " + hap + " 평균 : " + (hap / 5.0));
//      
//      
////      3. 팩토리얼
////      팩토리얼은 1부터 그 수까지의 모든 수의 곱이고 아래와 같이 표현된다.
////      5! = 1 * 2 * 3 * 4 * 5
////      7! = 1 * 2 * 3 * 4 * 5 * 6 * 7
////
////      수를 입력 받고 그 수의 팩토리얼을 출력하세요.
////      입력 받는 수의 최대값은 10이다.
////      입력 예시
////
////      수를 입력 하세요 : 8
////      출력 예시
////
////      8! = 40320
//      int fact = 1;
//      System.out.print("수를 입력 : ");
//      num = scan.nextInt();
//      
//      for(int i = 1; i <= num; i++) {
//         fact *= i;
//      }
//      System.out.println(num + "! = " + fact);
//      System.out.println();
      
//      4. 최소값
//      반복문으로 5개의 수를 입력 받아서 최소 값을 출력하세요.
//      입력값의 최대 값은 1000 입니다.
//      입력 예시
//
//      1 번째 수를 입력 하세요 : 
//      4
//      2 번째 수를 입력 하세요 : 
//      29
//      3 번째 수를 입력 하세요 : 
//      9
//      4 번째 수를 입력 하세요 : 
//      398
//      5 번째 수를 입력 하세요 : 
//      -4
//      출력 예시
//
//      최소값은 -4입니다.
//      System.out.println("1번째 수를 입력 : ");
//      int min = scan.nextInt(); // 입력값의 최대 값은 1000 입니다.
//      
//      for(int i = 2; i <= 5; i++) {
//         System.out.print(i + "번째 수를 입력 : ");
//         int number = scan.nextInt();
//         
//         
//         if(min > number) {
//            min = number;
//         }
//      }
//      System.out.println("최소값은 "  + min + "입니다.");
      
//      5. 약수 구하기
//      수를 입력 받아서 그 수의 약수를 모두 출력하세요.
//      입력 예시
//
//      수를 입력 하세요 : 24
//      출력 예시
//
//      1 2 3 4 6 8 12 24
      
      System.out.print("수를 입력 : ");
      int num1 = scan.nextInt();
      
      for(int i = 1; i <= num1; i++) {
         if(num1 % i == 0) {
            System.out.print(i + " ");
         }
      }
      
      
   }

}

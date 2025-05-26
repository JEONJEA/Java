package test.test04;

import java.util.Random;

public class LottoCheckerClass {

   // 당첨번호
   private int[] winningNumber = new int[6];

   // 당첨번호 추첨 기능
   public void drawLots() {

      // 임의의 숫자 6개 뽑는다.
      // 그 숫자를 배열에 순차적으로 저장한다.
      Random random = new Random();

      for (int i = 0; i < winningNumber.length; i++) {
         // 1 ~ 45
         int randomNumber = random.nextInt(45) + 1;
         winningNumber[i] = randomNumber;
         
         for(int j = 0; j < i; j++) {
            if(winningNumber[j] == randomNumber) {
               // 중복 확인
               i--;
               break;
            }
         }
      }
   }

   public void setWinningNumber(int num1, int num2, int num3, int num4, int num5, int num6) {
      winningNumber[0] = num1;
      winningNumber[1] = num2;
      winningNumber[2] = num3;
      winningNumber[3] = num4;
      winningNumber[4] = num5;
      winningNumber[5] = num6;
   }

   // 일치하는 개수
   public int checkCount(LottoClass lotto) {
      int[] numbers = lotto.getLotto();
      int count = 0;

      for (int i = 0; i < numbers.length; i++) {
         for (int j = 0; j < winningNumber.length; j++) {
            if (numbers[i] == winningNumber[j]) {
               count++;
               break;
            }
         }
      }

      return count;
   }

   public void printInfo() {
      System.out.print("당첨번호 : ");
      for (int i = 0; i < winningNumber.length; i++) {
         System.out.print(winningNumber[i] + " ");
      }
      System.out.println();
   }

   // 당첨 등수를 알려주는 기능
   public void printResult(LottoClass lotto) {
      int count = checkCount(lotto);
      
      switch(count) {
      case 6 : 
         System.out.println("1등");
         break;
      case 5 : 
         System.out.println("2등");
         break;
      case 4 : 
         System.out.println("3등");
         break;
      case 3 : 
         System.out.println("4등");
         break;
      case 2 : 
         System.out.println("5등");
         break;
      default : 
         System.out.println("꽝!");
         break;
      }
   }
   
   
   
   
//   private int[] numbers = new int[6];
//   private int count = 0;
//
//   Random rnd = new Random();
//
//   public void answerLotto() {
//      for (int i = 0; i < numbers.length; i++) {
//         numbers[i] = rnd.nextInt(1, 45);
//      }
//
//      System.out.print("당첨번호 : ");
//      for (int i = 0; i < numbers.length; i++) {
//         System.out.print(numbers[i] + " ");
//      }
//      System.out.println();
//   }
//
//   public void checkSudong(LottoClass lotto) {
//      count = 0;
//      int[] numbers = lotto.getSudong();
//      
//      System.out.print("수동 : ");
//
//      for (int i = 0; i < numbers.length; i++) {
//         System.out.print(numbers[i] + " ");
//      }
//
//      for (int i = 0; i < numbers.length; i++) {
//         for (int j = 0; j < numbers.length; j++) {
//            if (numbers[i] == numbers[j]) {
//               count++;
//            }
//         }
//      }
//
//      if (count == 6) {
//         System.out.println("1등");
//      } else if (count == 5) {
//         System.out.println("2등");
//      } else if (count == 4) {
//         System.out.println("3등");
//      } else if (count == 3) {
//         System.out.println("4등");
//      } else if (count == 2) {
//         System.out.println("5등");
//      } else {
//         System.out.println("꽝!");
//      }
//
//   }
//
//   public void checkJadong(LottoClass lotto) {
//      count = 0;
//      int[] numbers = lotto.getJadong();
//      
//      System.out.print("자동 : ");
//
//      for (int i = 0; i < numbers.length; i++) {
//         System.out.print(numbers[i] + " ");
//      }
//
//      for (int i = 0; i < numbers.length; i++) {
//         for (int j = 0; j < numbers.length; j++) {
//            if (numbers[i] == numbers[j]) {
//               count++;
//            }
//         }
//      }
//
//      if (count == 6) {
//         System.out.println("1등");
//      } else if (count == 5) {
//         System.out.println("2등");
//      } else if (count == 4) {
//         System.out.println("3등");
//      } else if (count == 3) {
//         System.out.println("4등");
//      } else if (count == 2) {
//         System.out.println("5등");
//      } else {
//         System.out.println("꽝!");
//      }

}

package test.test04;

import java.util.Random;

public class LottoClass {
   
   // 수업
   // 1 ~ 45, 6개의 숫자
   private int[] lotto = new int[6];
   
   // 수동 입력
   public void manual(int num1, int num2, int num3, int num4, int num5, int num6) {
      lotto[0] = num1;
      lotto[1] = num2;
      lotto[2] = num3;
      lotto[3] = num4;
      lotto[4] = num5;
      lotto[5] = num6;
   }
   
   // 자동 입력
   public void auto() {
      Random random = new Random();

      for (int i = 0; i < lotto.length; i++) {
         // 1 ~ 45
         int randomNumber = random.nextInt(45) + 1;
         lotto[i] = randomNumber;
         
         for(int j = 0; j < i; j++) {
            if(lotto[j] == randomNumber) {
               // 중복 확인
               i--;
               break;
            }
         }
      }
   }
   
   public int[] getLotto(){
      return lotto;
   }
   
   // 객체 설명 기능
   public void printInfo(){
      System.out.print("Lotto : ");
      for(int i = 0; i < lotto.length; i++) {
         System.out.print(lotto[i] + " ");
      }
      System.out.println();
   }
   
   
//   private int[] numbers = new int[6];
//   
//   Random rnd = new Random();
//   
//   public void sudong(int num1, int num2, int num3, int num4, int num5, int num6) {
//      numbers[0] = num1;
//      numbers[1] = num2;
//      numbers[2] = num3;
//      numbers[3] = num4;
//      numbers[4] = num5;
//      numbers[5] = num6;
//   }
//   
//   public void jadong() {
//      for(int i = 0; i < numbers.length; i++) {
//         numbers[i] = rnd.nextInt(45) + 1;
//         
//         for (int j = 0; j < i; j++) { 
//             if (numbers[i] == numbers[j]) {
//                i--;
//                break;
//             }
//          }
//         
//      }
//   }
//   
//   
//   public int[] getSudong() {
//      return numbers;
//   }
//   public int[] getJadong() {
//      return numbers;
//   }
   
   
}

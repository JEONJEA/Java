package ex;

import java.util.Scanner;

public class Ex01 {

   public static void main(String[] args) {

      // 문자열
      String text1 = "Hello World";

      System.out.println(text1);

      // 문자열 연산
      int number = 10;

      // 문자열이 하나라도 포함된 더하기 연산은 문자열 연산이 된다.
      System.out.println("숫자 : " + number);
      System.out.println(text1 + number);

      String text2 = "!!!";

      System.out.println(text1 + text2);
      String newText = text1 + text2;

      System.out.println(newText);

      // 문자열 입력
      Scanner scan = new Scanner(System.in);

      System.out.print("문자열 입력 : ");
      String input1 = scan.next();
      // scan.next(); <- 단어 출력
      System.out.println("출력 : " + input1);

      // next로 출력하면 Stream에는 \n이 남아있음
      scan.nextLine(); // 으로 비움

      // 입력 불가능
      System.out.print("문자열 입력 : ");
      String input2 = scan.nextLine();
      // scan.nextLine(); <- 문장 출력
      System.out.println("한 줄 출력 : " + input2);
      System.out.println();
      
      // 문자열 배열
      String[] texts = { "apple", "bear", "car" };
      
      for(int i = 0; i < texts.length; i++) {
         System.out.print(texts[i] + " ");
      }

   }

}

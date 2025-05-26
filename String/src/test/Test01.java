package test;

import java.util.Scanner;

public class Test01 {

   public static void main(String[] args) {

//      1. 문자열 출력
//      문자열 변수를 세개 만들어서 아래 문장의 단어를 하나씩 저장하세요.
//      세 변수를 이용해서 아래 내용처럼 출력하세요.
//      Oh My God
//      String[] list = { "Oh", "My", "God" };
//      
//      for(int i = 0; i < list.length; i++) {
//         System.out.print(list[i] + " ");
//      }
//      System.out.println();

      String num1 = "Oh";
      String num2 = "My";
      String num3 = "God";

      System.out.println(num1 + " " + num2 + " " + num3);

//      2. 문자열 입력
//      id를 입력 받고, 아래와 같이 환영 메시지를 출력하세요.
//      Welcome! id
//      입력 예시
//
//      ID를 입력 하세요 : hagulu
//      출력 예시
//
//      Welcome! hagulu
      Scanner scan = new Scanner(System.in);

      System.out.print("ID를 입력 : ");
      String id = scan.nextLine();

      System.out.println("Welcome! " + id);

//      3. 문자열 배열
//      아래와 같이 문장을 입력 하고, 이 문장의 단어를 하나씩 문자열 배열에 저장하세요.
//      저장된 단어를 한 줄에 하나씩 출력하세요.
//      입력 예시
//
//      Why so serious
//      출력 예시
//
//      Why 
//      so
//      serious
//      
//      String str1 = scan.next();
//      String str2 = scan.next();
//      String str3 = scan.next();
//
//      String[] strr = { str1, str2, str3 };
      
      String[] strr = new String[3];
      
      // 바로 배열에 저장
      for(int i = 0 ; i < strr.length; i++) {
         strr[i] = scan.next();
      }
//      strr[0] = scan.next();
//      strr[1] = scan.next();
//      strr[2] = scan.next();

      for (int i = 0; i < strr.length; i++) {
         System.out.println(strr[i]);
      }
      
      // String str = scan.next()를 쓴 다음에는 
      // String strr = scan.nextLine()으로 입력 불가능
      // scan.next()로 공백을 빼줘야함
      
   }

}

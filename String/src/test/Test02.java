package test;

import java.util.Scanner;

public class Test02 {

   public static void main(String[] args) {
//      1. 정수 문자열 변환
//      아래와 같이 생년월일이 저장된 정수 변수가 있다.
//      해당 변수를 아래와 같이 생년월일을 표시하는 문자열로 변환하고 출력하세요.
//      int year = 2000;
//      int month = 11;
//      int day = 15;
//      출력 예시
//
//      20001115
      int year = 2000;
      int month = 11;
      int day = 15;

//      String stryear = String.valueOf(year);
//      String strmonth = String.valueOf(month);
//      String strday = String.valueOf(day);
//      
//      System.out.println(stryear + strmonth + strday);

      // 수업
      System.out.println(year + "" + month + day);

//      2. 문자열 정수 변환
//      아래와 같이 생년이 저장된 String 이 있을 때 올해 나이를 출력 하세요 (한국 나이)
//      String yearString = "1995";
//      출력 예시
//
//      1995년생의 나이는 29살
      String yearString = "1995";

      int yearr = Integer.parseInt(yearString);

      System.out.println(yearString + "년생의 나이는 " + (2024 - yearr + 1) + "살");

//      3. 개수 세기
//      아래 배열에 물품 목록이 저장되어 있다.
//      String[] goods = {"새우깡", "육개장", "신라면", "코카콜라", "육개장", "육개장", "새우깡", "신라면"};
//      제품명을 입력받고 해당 제품이 배열에 몇 개 있는지 출력하세요.
//      입력 예시
//
//      제품명 : 육개장
//      출력 예시
//
//      3개
      Scanner scan = new Scanner(System.in);

      String[] goods = { "새우깡", "육개장", "신라면", "코카콜라", "육개장", "육개장", "새우깡", "신라면" };

      System.out.print("제품명 : ");
      String good = scan.nextLine();

      int count = 0;

      for (int i = 0; i < goods.length; i++) {
//         if(goods[i] == good) {   // equals 함수를 사용해야 함 
//            count++;
//         }
         if (goods[i].equals(good)) {   //  == good.equals(goods[i]) 
            count++;
         }
      }
      System.out.println(count + "개");
   }

}

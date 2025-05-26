package ex;

import java.util.ArrayList;
import java.util.List;

public class Ex01 {

   public static void main(String[] args) {

      List<Integer> integerList = new ArrayList<>(); // new ArrayList<Integer>();
      
      // 값 추가
      integerList.add(25);
      integerList.add(10);
      System.out.println(integerList);
      
      
      // 값 삽입
      integerList.add(1, 20); // (index, 값)
      System.out.println(integerList);
      
      
      // 하나의 값 얻어오기
      Integer number = integerList.get(2); // 2번 index의 값 가져옴
      System.out.println(number);
      
      int number2 = integerList.get(1);
      System.out.println(number2);
      
      
      // 값 수정
      integerList.set(1, 15); // (index, 바꿀 값)
      System.out.println(integerList);
      
      
      // 값 삭제
      integerList.remove(0); // 0번 index 값 삭제
      System.out.println(integerList);
      
      
      
      // 문자열 배열
      List<String> stringList = new ArrayList<>();
      stringList.add("apple");
      stringList.add("bear");
      stringList.add("chair");
      
      System.out.println(stringList);
      
      
      // 값 삭제
      stringList.remove("bear");
      System.out.println(stringList);
      
      
      
      
      
      
   }

}

package test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Test02 {

   public static void main(String[] args) {

//      1. List 만들기
//      리스트에 주어진 값들을 넣으세요.
//      20 3 5 84 17
      List<Integer> intList = new ArrayList<>();

      intList.add(20);
      intList.add(3);
      intList.add(5);
      intList.add(84);
      intList.add(17);

      
//      2. 최소값 구하기
//      List에서 가장 작은 값을 출력하세요.
//      for문을 사용하세요.(향상된 for문 X)
//      출력 예시
//
//      3
      Integer number = intList.get(0);
      for (int i = 1; i < intList.size(); i++) {
         if (number > intList.get(i)) {
            number = intList.get(i);
         }
      }
      System.out.println(number);

      
//      3. 합계 구하기
//      List 요소들의 총 합계를 구하세요.
//      Iterator를 사용하세요.
//      출력 예시
//
//      129
      Integer sum = 0;

      Iterator<Integer> iter = intList.iterator();
      while (iter.hasNext()) {
         int num = iter.next();
         sum += num;
      }
      System.out.println(sum);

      
//      4. 리스트 삭제
//      List 에서 짝수 인 값을 모두 삭제하고 전체 값을 출력 하세요.
//      [3, 5, 17]
//      for(int i = 0; i < intList.size(); i++) {
//         if(intList.get(i) % 2 == 0) {
//            intList.remove(i);
//         }
//      }
//      System.out.println(intList);

      // 수업
      iter = intList.iterator(); // 다시 iterator를 해주어야 함

      while (iter.hasNext()) {
         int num = iter.next();

         if (num % 2 == 0) {
            iter.remove();
         }
      }

      System.out.println(intList);

      
   }

}

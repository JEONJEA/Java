package ex;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ex03 {

   public static void main(String[] args) {

      List<Integer> numberList = new ArrayList<>();

      numberList.add(4);
      numberList.add(2);
      numberList.add(8);
      numberList.add(7);
      numberList.add(3);

      // 특정 값(객체)이 리스트에 존재하는지 확인
      // 7이 있는지 확인
      System.out.println(numberList.contains(7));

      if (numberList.contains(8)) {
         System.out.println("8이 존재한다.");
      }

      // 정렬(sorting)
      // Bubble sort(버블 정렬)
      // Insertion sort(삽입 정렬)
      // selection sort(선택 정렬)
      
      // 오름차순 -> 1 2 3 4 5
      numberList.sort(Comparator.naturalOrder());
      System.out.println(numberList);

      // 내림차순 -> 5 4 3 2 1
      numberList.sort(Comparator.reverseOrder());
      System.out.println(numberList);
      
      
      

   }

}

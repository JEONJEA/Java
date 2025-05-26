package ex;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Ex01 {

   public static void main(String[] args) {

      // Set
      // 
      
      Set<Integer> set1 = new HashSet<>();
      
      // 무조건 오름차순 정렬
      // 추가한 순서가 아님
      // 1. 순서가 없다. index가 없다.
      
      set1.add(1);
      set1.add(4);
      set1.add(2);
      
      System.out.println(set1);

      set1.add(2);
      // 2. 중복된 값은 저장되지 않는다.
      System.out.println(set1);
      
      // 일반적인 for문으로는 접근 불가 (index가 없음)
      for(int number : set1) {
         System.out.print(number + " ");
      }
      System.out.println();
      
      
      // Iterator
      Iterator<Integer> iter = set1.iterator();
      
      while(iter.hasNext()) {
         int number = iter.next();
         System.out.print(number + " ");
      }
      System.out.println();
      
      
      
   }

}

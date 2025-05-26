package ex;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Ex02 {

   public static void main(String[] args) {

      // 과일이름이 저장된 리스트
      List<String> fruitList = new ArrayList<>();

      fruitList.add("apple");
      fruitList.add("banana");
      fruitList.add("grape");

      for (int i = 0; i < fruitList.size(); i++) {
         String fruit = fruitList.get(i);
         System.out.print(fruit + " ");
      }
      System.out.println();

      
      // 향상된 for문 = foreach
      for (String fruit : fruitList) {
         System.out.print(fruit + " ");
      }
      System.out.println();
      
      
      // Iterator
      Iterator<String> iter = fruitList.iterator();
      
      while(iter.hasNext()) {
         String fruit = iter.next();
         System.out.print(fruit + " ");
//         if(fruit.equals("banana")) {
//            iter.remove();
//         }
      }
      System.out.println();
      
      
      
      
      
      
      
      
   }

}

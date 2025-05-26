package ex;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Ex01 {
   // Map
   public static void main(String[] args) {

      // 맵
      // 회원 ID에 매칭된 이름을 저장
      // hagulu yu bada ohndar
      // 김인규 유재석 바다 김인규

      Map<String, String> memberMap = new HashMap<>();

      memberMap.put("hagulu", "김인규");
      memberMap.put("yu", "유재석");
      memberMap.put("bada", "바다");
      memberMap.put("ohndar", "김인규");

      System.out.println(memberMap);

      // 값 얻어오기
      String name = memberMap.get("bada");
      System.out.println(name);

      // 값 수정
      // ohndar -> 박명수
      memberMap.put("ohndar", "박명수");

      System.out.println(memberMap);

      // 특정 키가 존재하는지 확인
      if (memberMap.containsKey("yu")) {
         System.out.println("yu가 있음");
         // 특정 키가 존재하는지 명확하지 않은 경우
         System.out.println(memberMap.get("yu"));
      }

      // 없는 키의 벨로 접근
      // null이 return된다
      String result = memberMap.get("marondal");
      System.out.println(result);
//      result.length(); // null상태에서 호출하면 오류뜸

      // 비워져 있는 상태
      String tmp = null;

      
      
      
      // 맵에 대한 반복문
      // 흔한 일은 아님, 키를 통해 얻어 오는 것이 일반적
      // 가끔 사용함

      // 키들의 목록을 얻어온다
      // 키들의 목록을 반복문으로 키 값을 얻어 오고, 키를 통해 맵에서 값을 얻어 온다.
      Set<String> keySet = memberMap.keySet();
      
      for(String id : keySet) {
         String value = memberMap.get(id);
         System.out.println(value);
      }
      
      
      
      
      
      
      
   }

}

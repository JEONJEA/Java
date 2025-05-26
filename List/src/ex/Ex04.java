package ex;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Ex04 {

   public static void main(String[] args) {

      // 회원 정보를 저장하는 리스트
      // 이름, 전화번호
      List<Member> memberList = new ArrayList<>();

      Member me = new Member("김인규", "010-1234-5678"); // 변수에 저장하여 추가

      memberList.add(me);
      memberList.add(new Member("유재석", "010-0000-9999")); // 생성과 동시에 추가 가능
      memberList.add(new Member("하하", "010-9999-3333"));
      memberList.add(new Member("유재석", "010-9876-5432"));

      System.out.println(me);
      System.out.println(memberList);

      // 리스트에 첫 번째 객체의 이름 출력
      Member firstMember = memberList.get(0);
//      System.out.println(firstMember.getName());

      String firstName = firstMember.getName();
      System.out.println(firstName);

      for (int i = 0; i < memberList.size(); i++) {
         // 리스트 안에 하나의 객체를 다루는 과정
         Member member = memberList.get(i);
         System.out.print(member.getName() + " ");
      }
      System.out.println();

      // 모든 멤버 전화번호 출력
      for (Member member : memberList) {
         System.out.print(member.getPhoneNumber() + " ");
      }
      System.out.println();

      // 모든 멤버의 정보를 김인규(5678) 형태로 출력
      Iterator<Member> iter = memberList.iterator();

      while (iter.hasNext()) {
         Member member = iter.next();
         
         String name = member.getName();
         String phoneNumber = member.getPhoneNumber();
         
         String partPhoneNumber = phoneNumber.substring(9);
         
         System.out.print(name + "(" + partPhoneNumber + ")");
         
         
      }
      
      
      
      
      
      
      
      
      
      
      
      

   }

}

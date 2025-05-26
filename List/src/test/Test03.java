package test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Test03 {

   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);
//      1. id 중복 체크
//      아래와 같이 회원 가입된 id 목록이 주어진다.
//      ["hagulu", "happy", "google", "bts", "iu", "cuteboy"]
//      id 를 입력 받고, id 가 중복 될경우 "중복입니다", 중복이 되지 않을 경우 "사용가능" 을 출력 하세요.
//      입력 예시
//
//      id : hagulu
//      출력 예시
//
//      중복 입니다.
//      List<String> strList = new ArrayList<>();
//      
//      strList.add("hagulu");
//      strList.add("happy");
//      strList.add("google");
//      strList.add("bts");
//      strList.add("iu");
//      strList.add("cuteboy");
//      
//      System.out.print("id : ");
//      String id = scan.nextLine();
//      
//      for(int i = 0; i < strList.size(); i++) {
//         if(strList.get(i) == id) {
//            System.out.println("중복입니다.");
//            break;
//            
//         }
//         else {
//            System.out.println("사용가능");
//         }
//      }
      // 수업
      List<String> idList = new ArrayList<>();

      idList.add("hagulu");
      idList.add("happy");
      idList.add("google");
      idList.add("bts");
      idList.add("iu");
      idList.add("cuteboy");

      System.out.print("id : ");
      String target = scan.nextLine();

      if (idList.contains(target)) {
         System.out.println("중복입니다.");
      } else {
         System.out.println("사용가능");
      }

//      2. 체조 경기 평균 점수
//      체조 경기에서 아래와 같은 심사위원 점수가 집계 되었습니다.
//      최고점과 최저점을 제외한 나머지 점수의 평균을 구하세요.
//      for문으로 구현할 것
//
//      [8, 7, 6, 10, 9, 4]
//      출력 예시
//
//      최고점과 최저점을 제외한 평균 점수는 7.5
      List<Integer> intList = new ArrayList<>();

      intList.add(8);
      intList.add(7);
      intList.add(6);
      intList.add(10);
      intList.add(9);
      intList.add(4);

      intList.sort(Comparator.naturalOrder());

      intList.remove(intList.size() - 1);
      intList.remove(0);

      int sum = 0;
//      for (int i = 0; i < intList.size(); i++) {
//         sum += intList.get(i);
//      }
//      System.out.println("최고점과 최저점을 제외한 평균 점수는 " + sum / 4.0);
      for (int score : intList) {
         sum += score;
      }
      double average = sum / (double) intList.size();
      System.out.println("최고점과 최저점을 제외한 평균 점수는 " + average);

//      3. 로또 번호
//      Random 클래스를 이용해서 1~45 범위의 6개의 중복 되지 않는 숫자를 리스트에 저장 하세요.
//      저장된 숫자를 오름 차순으로 정렬해서 출력 하세요.
//      출력 예시
//
//      [3, 6, 19, 26, 37, 44]
//      Random rnd = new Random();
//
//      List<Integer> Lotto = new ArrayList<>();
//      for (int i = 0; i < 6; i++) {
//         int rndNum = rnd.nextInt(45) + 1;
//         
//         Lotto.add(i, rndNum);
//         for(int j = 0; j < i; j++) {
//            if(Lotto.get(j) == rndNum) {
//               Lotto.remove(j);
//               i--;
//               break;
//            }
//         }
//      }
//      Lotto.sort(Comparator.naturalOrder());
//      
//      System.out.println(Lotto);
      // 수업
      List<Integer> lotto = new ArrayList<>();

      Random random = new Random();

      for (int i = 0; i < 6; i++) {
         int randomNumber = random.nextInt(45) + 1;

         if (lotto.contains(randomNumber)) {
            // 중복된 값
            i--;
            continue; // 추가를 하지 않고 바로 반복문으로 이어짐
         }

         lotto.add(randomNumber);
      }
      lotto.sort(Comparator.naturalOrder());

      System.out.println(lotto);

//      4. 회원 추가하기
//      회원관리 리스트를 만든다.
//
//      [우솝, 루피, 상디, 나미, 로빈]
//      새로 입력할 이름을 기존 리스트에 추가한다.
//      만약 동명이인이 있을 경우 회원명 뒤에 숫자를 붙인다.
//      (새로 입력할 이름들을 다른 리스트에 넣어두고 시작하기)
//
//      프랑키
//      루피
//      쵸파
//      로빈
//      루피
//      출력 예시
//
//      [우솝, 루피, 상디, 나미, 로빈, 프랑키, 루피1, 쵸파, 로빈1, 루피2]

      List<String> memberList = new ArrayList<>();
      memberList.add("우솝");
      memberList.add("루피");
      memberList.add("상디");
      memberList.add("나미");
      memberList.add("로빈");

      List<String> newMemberList = new ArrayList<>();
      newMemberList.add("프랑키");
      newMemberList.add("루피");
      newMemberList.add("쵸파");
      newMemberList.add("로빈");
      newMemberList.add("루피");

      for (int i = 0; i < newMemberList.size(); i++) {
         String newMember = newMemberList.get(i);
         int count = 1;

         while (memberList.contains(newMember)) {
            newMember = newMemberList.get(i) + count;
            // newMemberList.get(i) - 숫자가 안 붙어 있는 원본에 숫자를 더해야 루피2가 됨.
            count++;
         }
         memberList.add(newMember);
      }
      System.out.println(memberList);

   }

}

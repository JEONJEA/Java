package ex.ex02;

public class Ex02 {

   public static void main(String[] args) {

      // 개발자 취업 준비생 -- 네이버 자바 프로그래머 공고 지원
      // 네이버 -- 자바 프로그래머 공고 

      JobApplicant applicant = new JobApplicant("김인규" , 4.23);
      
      System.out.println(applicant);
      
      Naver naver = new Naver();

      naver.setHeadcount(2547);
      
      System.out.println(naver);
      
      naver.recruitJavaProgrammer(applicant);
      
      
      
      
   }

}

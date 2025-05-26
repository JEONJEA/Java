package ex.ex02;

public class Naver {

   // 사명, 인원수
   
   private String name;
   private int headcount;
   
   public Naver() {
      this.name = "네이버";
   }
   
   public void setHeadcount(int headcount) {
      this.headcount = headcount;
   }
   
   // 회사 소개 기능
   @Override
   public String toString() {
      return "저희 회사는 " + name + "입니다. 사원 수는 " + headcount + "입니다.";
   }
   
   // 자바 프로그래머 채용 공고 기능
   // 지원 요건
   // JavaProgrmming 인터페이스를 구현한 객체만 파라미터로 전달 받는다.
   public void recruitJavaProgrammer(JavaProgramming applicant) {
      
      System.out.println(applicant);
      applicant.objectOriented();
   }
   
   
   
   
}

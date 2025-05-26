package ex.ex02;

public class JobApplicant implements JavaProgramming {

   // 이름, 학점
   private String name;
   private double grade;
   
   public JobApplicant(String name, double grade) {
      this.name = name;
      this.grade = grade;
   }
   
   // 자기소개 기능
   @Override
   public String toString() {
      return "저는 " + name + "입니다. 학점은 " + grade + "입니다. 잘 부탁합니다.";
   }
   
   @Override
   public void objectOriented() {
      System.out.println("객체 지향 프로그래밍은 클래스로 설계하고 객체로 생성하는 거임");
   }
   
   
}

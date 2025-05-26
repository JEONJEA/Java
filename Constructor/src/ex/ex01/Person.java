package ex.ex01;

public class Person {

   // 멤버변수
   // 이름, 생년월일
   // private 사용하면 접근 제어
   private String name;
   private String birthday;

   // 생성자
   // 파라미터가 없는 생성자
   // 기본 생성자
//   Person() {
//      System.out.println("생성");
//   }

   // 생성자가 하나라도 추가되면, 기본 생성자는 사라진다.
   public Person(String name, String birthday) {
      // this. <- 
      this.name = name;
      this.birthday = birthday;
   }

   // 객체 정보를 출력하는 기능
   public void printInfo() {
      System.out.println("이름 : " + name + ", 생년월일 : " + birthday);
   }

   // name 멤버변수 값을 수정하는 기능
   // setter
   public void setName(String name) {
      this.name = name; 
   }
   
   // birthday 값을 돌려주는 기능
   // getter
   public String getBirthday() {
      return birthday;
   }
   
   
   
   
   
}

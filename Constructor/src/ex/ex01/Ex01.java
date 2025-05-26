package ex.ex01;

public class Ex01 {

   public static void main(String[] args) {

      // 기본 생성자
//      Person me = new Person();
      
      Person me = new Person("김인규", "20020627");

      // private 사용하면 사용 불가
//      me.name = "20041103";
//      me.birthday = "김인규";

      me.printInfo();
      
      // 이름 변경
//      me.name = "김선재"; // 직접 변경 불가능
      me.setName("김선재"); // 이름 변경
      
      me.printInfo();
      
      // 생년월일만 출력
//      System.out.println(me.birthday); // 출력 불가능
      String  birthday = me.getBirthday();
      System.out.println(birthday);
      
      System.out.println(me.getBirthday());
      
      
   }

}

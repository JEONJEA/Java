package ex;

public class Person {
                    // extends Object
   // 이름, 나이
   private String name;
   private int age;
   
   public Person(String name, int age) {
      this.name = name;
      this.age = age;
   }
   
   // 객체를 설명하는 문자열 리턴
   @Override
   public String toString() {
      
      return "이름 : " + name + ", 나이 : " + age;
   }
   
   
   
   
   
}

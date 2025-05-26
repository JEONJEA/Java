package ex;

public class Ex01 {

   public static void main(String[] args) {

//      new Animal();  -- 추상 클래스는 객체를 생성할 수 없다.

      Dog dog = new Dog();
      
      dog.lash();
      dog.eat();
      dog.cry();
      
      Animal animal = dog;
      
      animal.cry();
      animal.eat();
      
      
      
   }

}

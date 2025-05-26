package ex;

// 추상 클래스를 상속받으면 
// 추상 클래스가 되어야 한다.
public class Dog extends Animal {
   
   @Override 
   public void cry() {
      System.out.println("멍멍");
   }
   
   public void lash() {
      System.out.println("살랑살랑");
   }
   
   
   
}

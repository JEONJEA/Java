package ex.ex01;

public class Dog implements Animal {
   
   // implements
   // Animal의 모든 메소드를 사용해야함
   
   @Override
   public void eat() {
      System.out.println("냠냠");
   }
   
   @Override
   public void cry() {
      System.out.println("멍멍!!");
   }
   
   public void lash() {
      System.out.println("살랑살랑");
   }
   
}

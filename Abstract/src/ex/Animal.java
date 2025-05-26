package ex;


// 추상 클래스
// 상속을 위한 부모 클래스로 활용
public abstract class Animal {
   
   // 먹이를 먹는 기능
   public void eat() {
      System.out.println("냠냠");
   }
   
   // 울음 기능
   // 자식 클래스에서 재정의를 통해 활용
   // 추상 메소드
   public abstract void cry(); 
   
   
}

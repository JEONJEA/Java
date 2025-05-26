package test;

public class Runnable extends Thread {

   private String umm;

   public Runnable(String umm) {
      this.umm = umm;
   }

   @Override
   public void run() {
      // 구현 내용이 새로운 Thread에서 수행된다.
      // 특정 문자열을 10번 출력하기
      for (int i = 0; i < 5; i++) {
         System.out.println(umm);
         // 0.5초 쉬었다가 수행
         try {
            Thread.sleep(1000);
         } catch (InterruptedException e) {
            
         }
      }
      
   }

}

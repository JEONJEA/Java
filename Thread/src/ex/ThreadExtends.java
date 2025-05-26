package ex;

public class ThreadExtends extends Thread {

   private String resource;
   
   public ThreadExtends(String resource) {
      this.resource = resource;
   }
   
   
   @Override
   public void run() {
      // 구현 내용이 새로운 Thread에서 수행된다.
      // 특정 문자열을 10번 출력하기
      for (int i = 0; i < 10; i++) {
         System.out.println(resource);
         // 0.5초 쉬었다가 수행
         try {
            Thread.sleep(500);
         } catch (InterruptedException e) {
            
         }
      }
      
   }

}

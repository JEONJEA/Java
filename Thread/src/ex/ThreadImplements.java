package ex;

public class ThreadImplements implements Runnable {
   
   private String resource;
   
   public ThreadImplements(String resource) {
      this.resource = resource;
   }
   
   @Override
   public void run() {
      for(int i = 0; i < 10; i++) {
         System.out.println(resource);
         
         try {
            Thread.sleep(500);
         } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         }
      }
   }
   
   
   
   
}

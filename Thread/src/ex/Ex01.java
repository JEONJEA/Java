package ex;

public class Ex01 {

   public static void main(String[] args) {

//      ThreadExtends thread1 = new ThreadExtends("#####");
//      ThreadExtends thread2 = new ThreadExtends("@@@@@");
//      
//      thread1.start();
//      thread2.start();
      
      ThreadImplements threadImple = new ThreadImplements("####");
      
      Thread thread = new Thread(threadImple);

      thread.start();
      
      // 특정 thread가 끝나기를 기다리기
      try {
         thread.join();
      } catch (InterruptedException e) {
         // TODO Auto-generated catch block
         e.printStackTrace();
      }
      
      
      System.out.println("끝");
      
      
      
   }

}

package test;

public class Test01 {

   public static void main(String[] args) {


//      1. 동물원
//      다음 조건을 Runnable 인터페이스를 구현해서 작성하세요.
//
//      동물원에 동물 3마리가 있다.
//      각 동물들은 1초에 한번씩 울음소리를 낸다.
//      항상 2마리의 동물이 먼저 울고 남은 한마리 동물이 나중에 운다.
//      각 동물은 5번씩만 울고 잠에 든다.
//
//      출력 예시
//
//      어흥
//      음메~
//      음메~
//      어흥
//      어흥
//      음메~
//      음메~
//      어흥
//      음메~
//      어흥
//      히잉
//      히잉
//      히잉
//      히잉
//      히잉
      
      Runnable tiger = new Runnable("어흥");
      Runnable cow = new Runnable("음메");
      Runnable horse = new Runnable("히잉");
      
      Thread tigerThread = new Thread(tiger);
      Thread cowThread = new Thread(cow);
      
      Thread horseThread = new Thread(horse);
      
      tigerThread.start();
      cowThread.start();
      
      try {
         tigerThread.join();
         cowThread.join();
      } catch (InterruptedException e) {
         // TODO Auto-generated catch block
         e.printStackTrace();
      }
      
      horseThread.start();
      
      
      
//      ho.start();
//      um.start();
//      
//      
//      
//      
//      try {
//         Thread.sleep(5000);
//      } catch (InterruptedException e) {
//         // TODO Auto-generated catch block
//         e.printStackTrace();
//      }
//      
//      hi.start();
      
      

   }

}

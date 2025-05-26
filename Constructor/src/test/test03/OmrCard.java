package test.test03;

public class OmrCard {

   // 이름, 학번, 5개의 마킹한 결과
   private String number;
   private String name;
   private int[] marking = new int[5];

   public OmrCard(String number, String name) {
      this.number = number;
      this.name = name;
   }

   public void setMarking(int number1, int number2, int number3, int number4, int number5) {
      marking[0] = number1;
      marking[1] = number2;
      marking[2] = number3;
      marking[3] = number4;
      marking[4] = number5;
   }
   
   public void setMarking(int number, int answer){
      marking[number - 1] = answer; // 1번에 3번
   }

   public void printInfo() {
      System.out.println("이름 : " + name);
      System.out.println("학번 : " + number);
      System.out.print("마킹한 답 : ");
      for (int i = 0; i < marking.length; i++) {
         System.out.print(marking[i] + " ");
      }
      System.out.println();
   }

   public int[] answer() {
      
      return marking;
   }
   
   // marking 배열 리턴
   public int[] getMarking() {
      return marking;
   }
   
   public String getName() {
      return name;
   }
   public String getNumber() {
      return number;
   }

}

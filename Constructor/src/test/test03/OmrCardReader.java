package test.test03;

public class OmrCardReader {
//   private int[] rn = { 1, 3, 2, 5, 4 };
   private int count = 0;
//
//   OmrCard oc = new OmrCard("20202020", "전제서");
//
//   public void printScore(int[] marking) {
//      for (int i = 0; i < 5; i++) {
//         if (oc.answer()[i] == rn[i]) {
//            count += 20;
//         }
//      }
//      System.out.println("점수 : " + count);
//   }
//
//   public int[] answerr() {
//      
//      return oc.answer();
//   }
   private int[] answer = new int[5];

   public void setAnswer(int answer1, int answer2, int answer3, int answer4, int answer5) {
      answer[0] = answer1;
      answer[1] = answer2;
      answer[2] = answer3;
      answer[3] = answer4;
      answer[4] = answer5;
   }

   public void printInfo() {
      System.out.print("정답 : ");
      for (int i = 0; i < answer.length; i++) {
         System.out.print(answer[i] + " ");
      }
      System.out.println();
   }

   // 채점 기능
   public int checkScore(OmrCard oc) { // 파라미터가 omrcard가 되어야함
      int[] marking = oc.getMarking();
      
      for (int i = 0; i < answer.length; i++) {
         if (answer[i] == marking[i]) {
            count += 20;
         }
      }
      
      return count;
   }
   
   // 채점 결과 출력 기능
   public void printResult(OmrCard oc) {
      int score = checkScore(oc);
      
      System.out.println("이름 : " + oc.getName());
      System.out.println("학번 : " + oc.getNumber());
      System.out.println("점수 : " + score);
   }
   

}

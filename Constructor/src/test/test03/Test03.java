package test.test03;

public class Test03 {

   public static void main(String[] args) {

      OmrCard oc = new OmrCard("20202020", "전제서");

//      oc.setMarking(1, 3, 2, 5, 4);
      oc.setMarking(1, 1);
      oc.setMarking(2, 3);
      oc.setMarking(3, 2);
      oc.setMarking(4, 5);
      oc.setMarking(5, 4);

//      oc.printInfo();

//      ocr.printScore(oc.answer());

      OmrCardReader ocr = new OmrCardReader();

      ocr.setAnswer(1, 3, 2, 4, 5);

//      ocr.printInfo();
//
//      int score = ocr.checkScore(oc);
//      
//      
//      System.out.println("점수 : " + score);
      
      
      ocr.printResult(oc);
   }

}

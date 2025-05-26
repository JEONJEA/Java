package ex;

public class Ex01 {

   public static void main(String[] args) {

      // 배열
      // 여러 개의 값을 저장
      // 저장할 값이 준비된 형태
      // index : 0 1 2 3 4
      int[] scores = { 90, 95, 100, 85, 92 };

      // 저장할 값이 준비 안 된 상태일 때, 크기를 미리 지정
      int[] numbers = new int[10];

      System.out.println(scores[2]);

      // 다섯 번째 값
      System.out.println(scores[4]);
      // 두 번째 값
      System.out.println(scores[1]);

      // 값 수정
      scores[3] = 80;

      int index = 2;
      System.out.println(scores[index]);
      System.out.println(scores[index - 1]);
      
      for(int i = 0; i < scores.length; i++) {
         System.out.print(scores[i] + " ");
      }
      System.out.println();
      
      // 점수의 총합 구하기
      int 미친새끼야욕하지마;
      int sum = 0;
      
      for(int i = 0; i < scores.length; i++) {
         sum += scores[i];
      }
      System.out.println(sum); 
      
   }

}

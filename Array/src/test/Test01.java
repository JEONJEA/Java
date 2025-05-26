package test;

public class Test01 {

   public static void main(String[] args) {
      int[] numbers = { 3, 8, 9, 4, 2, 1, 7, 5 };
//      1. 배열 값 접근
//      배열의 4번째 값을 6으로 바꾸세요.

      numbers[3] = 6;
//      2. 배열 출력
//      배열에 값을 순서대로 출력하세요.
//      출력 예시
//
//      3 8 9 6 2 1 7 5 
      for (int i = 0; i < numbers.length; i++) {
         System.out.print(numbers[i] + " ");
      }
      System.out.println();

//      3. 배열 출력
//      배열에 값을 반대 순서(역순)로 출력하세요.
//      출력 예시
//
//      5 7 1 2 6 9 8 3 
      for (int i = numbers.length - 1; i >= 0; i--) {
         System.out.print(numbers[i] + " ");
      }
      System.out.println();

//      4. 배열 출력
//      배열에 짝수번째 위치에 있는 값들을 출력 하세요.
//      출력 예시
//
//      8 6 1 5 
      for (int i = 1; i < numbers.length; i += 2) {
         System.out.print(numbers[i] + " ");
      }
      System.out.println();

//      5. index
//      배열에 값들 중 2가 들어 있는 index를 출력하세요.
//      출력 예시
//
//      2가 들어 있는 index : 4
      for (int i = 0; i < numbers.length; i++) {
         if (numbers[i] == 2) {
            System.out.println("2가 들어 있는 index : " + i);
            break;
         }
      }
//      6. 최대값
//      배열에 값들 중 가장 큰 값을 출력 하세요
//      출력 예시
//
//      가장 큰 값 : 9

      // 최솟값 최댓값을 구할 때는 제일 처음 값을 기본값으로 세팅한다.
      int max = numbers[0];

      for (int i = 1; i < numbers.length; i++) {
         if (max < numbers[i]) {
            max = numbers[i];
         }
      }
      System.out.print("가장 큰 값 : " + max);
      System.out.println();

//      7. 최소값 index
//      배열에 값들 중 가장 작은 수가 저장된 index를 출력하세요.
//      출력 예시
//
//      최소값의 index : 5
//      int ma = numbers[0];
//      int min = 0;
//
//      for (int i = 0; i < numbers.length; i++) {
//         if (ma > numbers[i]) {
//            ma = numbers[i];
//            min = i;
//         }
//      }
//
//      System.out.print("최소값의 index : " + min);
//      System.out.println();
      
      // 수업
      int minIndex = 0;
      
      for (int i = 0; i < numbers.length; i++) {
         if(numbers[i] < numbers[minIndex]) {
            minIndex = i;
         }
      }
      System.out.println("최소값의 index : " + minIndex);
      

//      8. 합계
//      배열에 모든 수의 합을 출력 하세요
//      출력 예시
//
//      값의 합 : 41
      int sum = 0;

      for (int i = 0; i < numbers.length; i++) {
         sum += numbers[i];
      }
      System.out.println("값의  합 : " + sum);

   }

}

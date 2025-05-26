package test;

import java.util.Scanner;

public class Test02 {

	public static void main(String[] args) {
		
//		1. 자릿수 쪼개기
//		네 자릿수 숫자를 입력 받아서 천의 자리부터 한 줄씩 출력하세요.
//		입력 예시
//
//		입력
//		1234
//		출력 예시
//
//		1
//		2
//		3
//		4
  		Scanner scan = new Scanner(System.in);
		
		int number = scan.nextInt();
		
		System.out.println(number / 1000);
		System.out.println((number / 100) % 10);
		System.out.println((number / 10) % 10);
		System.out.println((number / 1) % 10);
//		2. 자릿수 쪼개기 역순
//		네 자릿수를 입력 받아서 일의 자리부터 한 줄씩 출력하세요.
//		입력 예시
//
//		입력
//		1234
//		출력 예시
//
//		4
//		3
//		2
//		1
		number = scan.nextInt();
		
		System.out.println((number / 1) % 10);
		System.out.println((number / 10) % 10);
		System.out.println((number / 100) % 10);
		System.out.println(number / 1000);
//		3. 자릿수 합 구하기
//		네 자릿수를 입력 받아서 각 자릿수의 합을 출력하세요.
//		입력 예시
//
//		입력
//		1234
//		출력 예시
//
//		합계는 10 입니다. 
		number = scan.nextInt();
		
		int num1 = ((number / 1) % 10) + ((number / 10) % 10) +
				((number / 100) % 10) + (number / 1000);
		
		System.out.println("합계는 " + num1 + " 입니다.");
//		4. 역순 출력
//		세 자리 수를 입력 받아서 역순으로 출력하세요
//		입력 예시
//
//		입력 : 123
//		출력 예시
//
//		출력 : 321
		System.out.print("입력 : ");
		number = scan.nextInt();
		
		int number1 = (number / 100);
		int number2 = ((number / 10) % 10);
		int number3 = ((number  % 10) % 10 );
		
		System.out.print("출력 : " + number3 + number2 + number1);
		
	}

}

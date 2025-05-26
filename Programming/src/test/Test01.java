package test;

import java.util.Scanner;

public class Test01 {

	public static void main(String[] args) {
		// 1
		Scanner scan = new Scanner(System.in);
		
		System.out.print("입력1 : ");
		int num1 = scan.nextInt();
		
		System.out.print("입력2 : ");
		int num2 = scan.nextInt();

		System.out.println("덧셈 : " + (num1 + num2));
		System.out.println("뺄셈 : " + (num1 - num2));
		System.out.println("곱셈 : " + (num1 * num2));
		System.out.println("나눗셈 : " + (num1 / num2));
		
		// 2
		System.out.print("입력1 : ");
		num1 = scan.nextInt();
		
		System.out.print("입력2 : ");
		num2 = scan.nextInt();
		
		System.out.println("몫 : " + (num1 / num2) + " 나머지 : " + (num1 % num2));
		
		// 3
		System.out.print("길이 : ");
		int llong = scan.nextInt();
		
		System.out.println("정사각형의 넓이 : " + llong*llong);
		
		// 4
		System.out.print("밑변 : ");
		int mit = scan.nextInt();
		
		System.out.print("높이 : ");
		int high = scan.nextInt();
		
		System.out.println("삼각형의 넓이 : " + (mit * high / 2.0));
		
		// 5
		System.out.print("x : ");
		int xx = scan.nextInt();
		
		System.out.print("y : ");
		int yy = scan.nextInt();
		
		int c;
		
		c = xx;
		xx = yy;
		yy = c;
		
		System.out.println("x : " + xx + " y : " + yy);
		
		System.out.print("초 : ");
		int time = scan.nextInt();
		
		System.out.println((time / 60) + "분 " + (time % 60) + "초");
	}

}

package ex.ex02;

public class Ex02 {

	public static void main(String[] args) {

		// 직사각형

		// 큰 직사각형
		Rectangle bigRectangle = new Rectangle();
		bigRectangle.width = 128;
		bigRectangle.height = 285;

		// 작은 직사각형
		Rectangle smallRectangle = new Rectangle();
		smallRectangle.width = 5;
		smallRectangle.height = 3;

//		System.out.println("큰 사각형 넓이 : " + (bigRectangle.width * bigRectangle.height));
//		System.out.println("작은 사각형 넓이 : " + (smallRectangle.width * smallRectangle.height));
		
		// 클래스에서 return 값
		System.out.println("큰 사각형 넓이 : " + bigRectangle.calculateArea());
		System.out.println("작은 사각형 넓이 : " + smallRectangle.calculateArea());

		// 작은 사각형 13개의 넓이
		System.out.println("작은 사각형 13개의 넓이 : " + smallRectangle.calculateArea(13));
		 
		bigRectangle.printInfo();
		smallRectangle.printInfo();
	}

}

package ex.ex02;

public class Rectangle {
	// 속성
	// 가로, 세로
	int width;
	int height;

	// 넓이를 구하는 기능
	// 멤버 함수, 메소드(method)
	int calculateArea() {
		int area = width * height;

		return area;
	}
	
	// 개수에 따른 넓이 구하는 기능
	// 메소드, 이름을 같은 이름으로 만들 수 있는 경우
	// 조건 : 파라미터의 개수, 파라미터 타입이 다른경우
	// Overloading(오버로딩)
	int calculateArea(int count) {
		 int area = width * height * count;
		 
		 return area;
	}
	
	// 객체를 설명해주는 기능
	// 멤버 변수 값을 확인하는 기능
	void printInfo() {
		System.out.println("가로 길이 : " + width + ", 세로 길이 : " + height);
	}
	
	
	
}

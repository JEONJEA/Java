package test.test01;

public class Test011 {

	public static void main(String[] args) {
		// 제조사, 모델명, 전화번호
//		Test01 t1 = new Test01();
//		
//		t1.brand = "갤럭시ZFilp3";
//		t1.model = "samsung";
//		t1.number = "010-1234-1234";
//		
//		System.out.println(t1.brand + " (" + t1.model + ")" + ": " + t1.number);
//				
//		Test01 t2 = new Test01();
//		
//		t1.brand = "iPhone 6";
//		t1.model = "apple";
//		t1.number = "010-1234-0123";
//		
//		System.out.println(t2.brand + " (" + t2.model + ")" + ": " + t2.number);

		Cellphone gallaxy = new Cellphone();

		gallaxy.maker = "Samsung";
		gallaxy.model = "갤럭시ZFlip6";
		gallaxy.phoneNumber = "010-1234-1234";

		Cellphone iPhone = new Cellphone();

		iPhone.maker = "apple";
		iPhone.model = "iPhone6";
		iPhone.phoneNumber = "010-0000-1111";

		System.out.println(gallaxy.model + " (" + gallaxy.maker + ")" + " : " + gallaxy.phoneNumber);
		System.out.println(iPhone.model + " (" + iPhone.maker + ")" + " : " + iPhone.phoneNumber);

		Student yu = new Student();

		yu.name = "유재석";
		yu.lesson = "java";
		yu.age = 21;
		yu.phoneNumber = "010-9999-8888";

		Student lee = new Student();

		lee.name = "이효리";
		lee.lesson = "웹 개발";
		lee.age = 23;
		lee.phoneNumber = "010-1234-9099";
		
		// 배열로 저장하여 반복문으로 한 번에 출력
		Student[] students = {yu, lee};

		for(int i = 0; i < students.length; i++) {
			Student student = students[i];
			
//			System.out.println(students[i].name + " (" + students[i].age + ") 수업 : " + students[i].lesson + ", 연락처 : " + students[i].phoneNumber);
			System.out.println(student.name + " (" + student.age + ") 수업 : " + students[i].lesson + ", 연락처 : " + student.phoneNumber);
		}
		
		
		
		
//		System.out.println(yu.name + " (" + yu.age + ") 수업 : " + yu.lesson + ", 연락처 : " + yu.phoneNumber);
//		System.out.println(lee.name + " (" + lee.age + ") 수업 : " + lee.lesson + ", 연락처 : " + lee.phoneNumber);
		

		
	}

}

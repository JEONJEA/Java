package ex.ex01;

public class ex01 {

	public static void main(String[] args) {

		// 과목이름, 성적, 석차
		// 객체 생성
		ScoreData korean = new ScoreData();
		korean.subject = "국어";
		korean.score = 80;
		korean.ranking = 12;
		
		//  국어 점수 : 80
		System.out.println(korean.subject + "점수 : " + korean.score);
		
		// 수학 성적 저장 객체 생성
		ScoreData math = new ScoreData();
		math.subject = "수학";
		math.score = 90;
		math.ranking = 8;
		
		System.out.println(math.subject + "점수 : " + math.score);
		
		
		
		
	}

}

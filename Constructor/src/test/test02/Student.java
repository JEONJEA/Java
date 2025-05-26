package test.test02;

public class Student {
   private String name;
   private String school;
   private String number;
   private String lesson;
   
   public Student(String name, String school, String number, String lesson) {
      this.name = name;
      this.school = school;
      this.number = number;
      this.lesson = lesson;
   }
   
   
   
   public void printInfo() {
      System.out.println(lesson + " 수업 : " + school + " " + name + "학생");
   }
   
   public void setSchool(String school) {
      this.school = school;
      System.out.println(name + "님의 학교가 " + this.school + "로 변경되었습니다.");
   }
   
//   public void message(String message) {
//      System.out.println(name + "학생에게 (" + number + ") 수업일정 메시지를 전송 합니다.");
//      this.message = message;
//      System.out.println(name + "학생에게 (" + number + ") " + message + " 라고 전송 합니다.");
//   }
   // 수업 일정 메시지 전송 기능
   public void sendScheduleMessage(){
      System.out.println(name + "학생에게 (" + number + ") 수업일정 메시지를 전송 합니다.");
   }
   
   // 메시지 전송 기능
   public void sendMessage(String message) {
      System.out.println(name + "학생에게 (" + number + ") " + message + " 라고 전송 합니다."); 
   }
   
   
}

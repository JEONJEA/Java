package test.test02;

public class Test02 {

   public static void main(String[] args) {
      
      Student student = new Student("김인규", "낙성대학교", "010-0000-1111", "java");

      student.printInfo();
      
      student.setSchool("첨성대학교");
      student.printInfo();
      
      student.sendScheduleMessage();
      student.sendMessage("잘하자!");
      System.out.println();
      
//      Galaxy galaxy = new Galaxy("삼성", "Galaxy", "12341234", "010-0000-1111");
      Galaxy galaxy = new Galaxy("Galaxy Z Flip3", "1234567890");
      
      galaxy.setNumber("010-111-2222");
      
      galaxy.printInfo();
      
      galaxy.callNumber("010-0000-9999");
      
      galaxy.sendMessage("000-1234-5678", "\"자니?\""); // \" \"    <- 문자열에서의 쌍따옴표 
      
      
      
      
      
      
      
   }

}
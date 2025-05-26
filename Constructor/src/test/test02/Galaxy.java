package test.test02;

public class Galaxy {
   private String brand;
   private String model;
   private String serialNumber;
   private String number;

   public Galaxy(String model, String serialNumber) {
      this.brand = "삼성";
      this.model = model;
      this.serialNumber = serialNumber;
   }
   
   // 전화번호 변경기능
   public void setNumber(String number) {
      this.number = number;
   }
   
//   public Galaxy(String brand, String model, String serialNumber, String number) {
//      this.brand = brand;
//      this.model = model;
//      this.serialNumber = serialNumber;
//      this.number = number;
//   }

   // 객체 정보 출력 기능
   public void printInfo() {
      System.out.println(brand + "에서 제조된 " + model + "입니다.");
      System.out.println("전화번호 : " + number);
      System.out.println("일련번호 : " + serialNumber);
   }
   
   // 전화 기능
   public void callNumber(String number) {
      System.out.println(number + "로 전화를 겁니다 뚜르르르르...");
   }
   
   public void sendMessage(String number, String message) {
      System.out.println(number + "로 "+ message + " 메시지를 전송 합니다.");
   }
}

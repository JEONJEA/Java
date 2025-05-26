package test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Test04 {

   public static void main(String[] args) {

//      제품 재고 관리
//      아래 내용을 관리하는 클래스를 설계하고, 아래 주어진 문제를 푸세요.
//      제고관리 Class
//      제품명, 가격, 재고
//
//      1. 제품 추가
//      아래 정보를 만든 클래스와 리스트를 이용해서 저장하고 출력 하세요.
//      제품명 : 새우깡  가격 : 1200 재고 : 150
//      제품명 : 육개장  가격 : 850 재고 : 30
//      제품명 : 신라면  가격 : 800 재고 : 15
//      제품명 : 천마표팝콘  가격 : 1500 재고 : 0
//      출력 예시
//
//      [(제품명 : 새우깡 가격 : 1200 재고 : 150), (제품명 : 육개장 가격 : 850 재고 : 30), (제품명 : 신라면 가격 : 800 재고 : 15), (제품명 : 천마표팝콘 가격 : 1500 재고 : 0)]
      List<Product> productList = new ArrayList<>();

      productList.add(new Product("새우깡", 1200, 150));
      productList.add(new Product("육개장", 850, 30));
      productList.add(new Product("신라면", 800, 15));
      productList.add(new Product("천마표팝콘", 1500, 0));

      System.out.println(productList);

//      2. 제품 제거
//      재고가 없는 상품을 리스트에서 삭제하고, 전체 리스트를 출력 하세요.
//      출력 예시
//
//      [(제품명 : 새우깡 가격 : 1200 재고 : 150), (제품명 : 육개장 가격 : 850 재고 : 30), (제품명 : 신라면 가격 : 800 재고 : 15)]

      Iterator<Product> iter = productList.iterator();

      while (iter.hasNext()) {
         Product product = iter.next();

         if (product.getStock() == 0) {
            iter.remove(); // iterator 삭제하는 법
         }
      }
      System.out.println(productList);

//      3. 제품 판매
//      판매한 제품명과 개수를 입력 받고, 가격을 계산하고, 재고 개수를 업데이트 하세요.
//      계산된 가격과 제품 리스트를 출력 하세요.
//      입력 예시
//
//      상품명 : 육개장
//      개수 : 7
//      출력 예시
//
//      가격 : 5950원
//      [(제품명 : 새우깡 가격 : 1200 재고 : 150), (제품명 : 육개장 가격 : 850 재고 : 23), (제품명 : 신라면 가격 : 800 재고 : 15)]
//      Scanner scan = new Scanner(System.in);

//      Iterator<Product> iterr = productList.iterator();
//
//      System.out.print("상품명 : ");
//      String productName = scan.nextLine();
//
//      System.out.print("개수 : ");
//      int productNumber = scan.nextInt();
//
//      while (iterr.hasNext()) {
//         
//         Product product = iterr.next();
//
//         if (product.getName().equals(productName)) {
//            
//            int price = product.getPrice() * productNumber;
//            
//            System.out.println("가격 : " + price + "원");
//
//            product.setStock(product.getStock() - productNumber);
//         }
//      }
//      System.out.println(productList);
      
      // 수업
      Scanner scan = new Scanner(System.in);
      
      System.out.print("상품명 : ");
      String productName = scan.nextLine();

      System.out.print("개수 : ");
      int productNumber = scan.nextInt();
      
      for(Product product : productList) {
         
         // 특정 제품명을 가진 객체를 찾기
         String name = product.getName();
         
         if(name.equals(productName)) {
            // 가격 계산
            int price = product.getPrice() * productNumber;
            System.out.println("가격 : " + price + "원");
            // 재고 수정
            product.setStock(product.getStock() - productNumber);
         }
      }

//      4. 재고 관리
//      재고가 적은 상품을 새롭게 수주 하려고 한다.
//      재고가 30개 이하인 상품의 정보를 출력 하세요.
//      출력 예시
//
//      (제품명 : 육개장 가격 : 850 재고 : 23)
//      (제품명 : 신라면 가격 : 800 재고 : 15)
//      Iterator<Product> iterrr = productList.iterator();
//
//      while (iterrr.hasNext()) {
//         Product product = iterrr.next();
//
//         if (product.getStock() <= 30) {
//            System.out.println(product);
//         }
//      }
      
      // 수업
      for(int i = 0; i < productList.size(); i++) {
         Product product = productList.get(i);
         
         int stock = product.getStock();
         
         if(stock <= 30) {
            System.out.println(product);
         }
         
      }

   }

}

package LambdaTest02;
//3-4번 : 인터페이스 객체 생성(익명클래스와 람다식 활용)
public class Print {
   public static void main(String[] args) {
      // 익명 클래스로 객체 생성
      StringTool st = new StringTool() {

         @Override
         public void strAdd() {
            System.out.println("hello " + "java");
         }
      };

      st.strAdd();

      // 람다식으로 객체 생성
      StringTool st2 = () -> System.out.println("hello " + "김영선");
      st2.strAdd();

//      void strAdd() {System.out.println("hello " + "java");}

//      1) 이름 삭제 () -> 추가
//      void () -> {System.out.println("hello " + "java");}
//      2) 반환타입 추론 가능 생략한다
//      () -> {System.out.println("hello " + "java");}
//      3) 매개변수가 없을 땐 () 생략 불가능
//      4) 실행문 1줄 {} ; 생략가능하다
//      () -> System.out.println("hello " + "java")

      // Func1 익명클래스로 객체 생성
      Func1 func1 = new Func1() {

         @Override
         public void addTen(int number) {
            System.out.println(number + 10);
         }
      };

      System.out.println(func1);
      func1.addTen(100);

      // Func1 람다식으로 객체 생성
      Func1 func2 = number -> System.out.println(number + 10);
      System.out.println(func2);

//      void addTen(int number) {
//         System.out.println(number + 10);
//      }

//      void (int number) -> { syso(number + 10); }
//      (int number) -> { syso(number + 10); }
//      (number) -> { syso(number + 10); }
//      number -> { syso(number + 10); }
//      number -> syso(number + 10)

   }
}

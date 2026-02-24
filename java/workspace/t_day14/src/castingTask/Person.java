
package castingTask;
public class Person {
   // 필드
   private String name;  //   private  = Person클래스 내부에서만 가능 
   private int age;
   private String birth;

   // 생성자
   public Person(String name) {
      super();
      this.name = name;
   }

   // 메소드
   public int getAge() { // 접근자가 private 이기 때문에 get 사용 get 
      return age;
   }

   public void setAge(int age) {
      this.age = age;
   }

   public String getBirth() {
      return birth;
   }

   public void setBirth(String birth) {
      this.birth = birth;
   }

   public String getName() {
      return name;
   }

   void introduce() {
      System.out.println("이름은 " + this.name + ", 나이는 " + this.age + "입니다");
   }

}

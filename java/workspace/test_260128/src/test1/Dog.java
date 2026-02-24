package test1;

class Animal { // animal 부모 클래스 

    void eat() {           // 먹는 기능을 하는 메소드 
        System.out.println("먹습니다");
    }
}

class Dog extends Animal { // Animal로부터 상속 받은 dog 클래스 
   String name;
   public Dog() {
      System.out.println("Dog 클래스 생성자 호출");
   }
   
   
    public Dog(String name) {
      super();
      this.name = name;
      System.out.println(this.name);
      System.out.println(this);
   }


   @Override    //오버라이딩  부모의 메소드를 자식이 재정의 하는 것 
    void eat() {
        System.out.println("강아지가 먹습니다");
    }


}
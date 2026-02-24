package castingTask;

class Animal {  // 클래스 Animal  
    public void cry() {   
    //  어떤 프로젝트이건 제한없이 접근 가능한 cry메소드
        System.out.println("Animal sound");
    // 출력 메소드 "Animal sound" 
    }
}

class Cat extends Animal { // Animal 로 부터 상속 받은 Cat 클래스 
    @Override // 오버라이딩  부모에 있는 메소드를 자식이 재정의
    public void cry() { 
        System.out.println("Meow");
    }
}

class Dog extends Animal { // Animal 로 부터 상속 받은 Dog클래스 
    @Override
    public void cry() { // 오버라이딩  부모에 있는 메소드를 자식이 재정의
        System.out.println("Woof");
    }
}

class Mouse extends Animal {
    @Override
    public void cry() { // 오버라이딩  부모에 있는 메소드를 자식이 재정의
        System.out.println("Squeak");
    }
}

public class AnimalMain {
    public static void main(String[] args) {
        Animal animal = new Animal();// Animal 클래스를 바탕으로 객체 생성
        Cat cat = new Cat(); //  cat 객체 인스턴스화 
        Dog dog = new Dog(); 
        Mouse mouse = new Mouse();

        printCrying(animal);  //메소드(인수)
        printCrying(cat); // 업 캐스팅 된 상황 
        printCrying(dog);
        printCrying(mouse);
    }

    public static void printCrying(Animal animal) { //사용자 정의 자료형 , 매개변수
        if (animal instanceof Cat) { // animal 변수가 Cat 타입인가? 
            Cat cat = (Cat) animal; // 다운 캐스팅 
            cat.cry();
        } else if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.cry();
        } else if (animal instanceof Mouse) {
            Mouse mouse = (Mouse) animal;
            mouse.cry();
        } else {
            animal.cry();
        }
    }
}


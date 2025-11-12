public class Zoo {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        Cat myCat = new Cat();

        System.out.print("The Dog Says:");
        myDog.makeSound();

        System.out.print("The Cat Says:");
        myCat.makeSound();

        System.out.println("---");

        System.out.print("The dog is sleeping:");
        myDog.sleep();

        Animal animal1 = new Dog();

        System.out.println("---");
        System.out.println("Polymorphic call 1:");
        animal1.makeSound();
    }
}

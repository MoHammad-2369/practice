public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("This is line number " + i);
        }

        Person me = new Person("Muhammad Hussain");
        System.out.print(me.getName());
        System.out.println(" ");

        Vehicle myCar = new Vehicle("Car", "Toyota", 120);
        System.out.println("My vehicle is a " + myCar.getType() + " named " + myCar.getName() + " with a speed of " + myCar.getSpeed() + " km/h.");
        
    }
}

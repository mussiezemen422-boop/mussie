
public class Main {

    public static void main(String[] args) {

        Car car = new Car();

        // car.go();

        Bicycle bike = new Bicycle();

        // bike.stop();

        System.out.println(car.doors);

        System.out.println("\nCar Details:");
        System.out.println("Number of wheels: " + car.wheels);
        System.out.println("Number of doors: " + car.doors);
        car.go();
        car.stop();

        System.out.println(bike.pedals);
        System.out.println("\nBicycle Details:");
        System.out.println("Number of wheels: " + bike.wheels);
        System.out.println("Number of pedals: " + bike.pedals);
        bike.go();
        bike.stop();





    }

}
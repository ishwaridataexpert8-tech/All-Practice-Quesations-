package Armstrong_Number;

class Vehicle {
    public void start() {
        System.out.println("The vehicle has successfully started.");
    }
}

class Car extends Vehicle {
    public void showSpeed() {
        System.out.println("The car is cruising at 80 km/h.");
    }
}

public class MainVehicle {
    public static void main(String[] args) {
        // Creating sub-class object
        Car myCar = new Car();
        
        // Calling inherited base method and sub-class method
        myCar.start();
        myCar.showSpeed();
    }
}


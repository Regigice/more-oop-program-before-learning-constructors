public class Car {

    String make = "Ford";
    String model = "Mustang";
    int year = 2025;
    double price = 10000.43;
    boolean isRunning = false;

    void start(){
         isRunning = true;
        System.out.println("you started the engine");
    }

    void stop(){
        isRunning = false;
        System.out.println("you stopped the engine");
    }

    void drive(){
        System.out.println("you drive the " + model);
    }

    void brake(){
        System.out.println("you brake the " + model );
    }
}

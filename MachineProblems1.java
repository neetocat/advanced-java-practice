class Vehicle {
    private String make;
    private String model;

    public Vehicle(String make, String model) {
        this.make = make;
        this.model = model;
    }

    // Getter and Setter for make

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    // Getter and Setter for model

    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    
    // display details of the vehicle
    public void displayInfo() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
    }

}

// class child inherits from class parent(vehicle)
class Car extends Vehicle {
    int numberOfDoors;

    public Car(String make, String model, int numberOfDoors) {
        super(make, model);
        this.numberOfDoors = numberOfDoors;
    }


    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
    } // added number of doors to the display info method
}


// set and display details of car object in the main method
public class MachineProblems1 {
    public static void main(String[] args) {
        Car mySportsCar = new Car("Honda", "Civic", 4); //set
        mySportsCar.displayInfo(); //display

        // use setters to change the make and model of the car
        mySportsCar.setMake("Toyota");
        mySportsCar.setModel("Corolla");
        mySportsCar.displayInfo(); //display updated details
    }
}
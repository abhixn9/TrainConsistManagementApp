// UC14: Handle Invalid Bogie Capacity using Custom Exception

class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

class PassengerBogie {
    private String type;
    private int capacity;

    // Constructor with validation
    public PassengerBogie(String type, int capacity) throws InvalidCapacityException {

        // Fail-fast validation
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }

        this.type = type;
        this.capacity = capacity;
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Bogie Type: " + type + ", Capacity: " + capacity;
    }
}

public class TrainConsistApp {

    public static void main(String[] args) {

        try {
            // Valid bogie
            PassengerBogie b1 = new PassengerBogie("Sleeper", 72);
            System.out.println("Created: " + b1);

            // Another valid bogie
            PassengerBogie b2 = new PassengerBogie("AC Chair", 50);
            System.out.println("Created: " + b2);

            // Invalid bogie (will throw exception)
            PassengerBogie b3 = new PassengerBogie("First Class", 0);
            System.out.println("Created: " + b3);

        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Program continues
        System.out.println("Program continues safely...");
    }
}
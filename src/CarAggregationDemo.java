public class CarAggregationDemo {

    // Engine class
    static class Engine {
        private String type;

        public Engine(String type) {
            this.type = type;
        }

        public void showEngine() {
            System.out.println("Engine type: " + type);
        }
    }

    // Car class
    static class Car {
        private Engine engine;

        public Car(Engine engine) {
            // Engine is passed in from outside
            this.engine = engine;
        }

        public void showCar() {
            System.out.println("Car has engine:");
            engine.showEngine();
        }
    }

    // Main method
    public static void main(String[] args) {
        // Create Engine independently
        Engine myEngine = new Engine("V8");

        // Pass Engine into Car
        Car myCar = new Car(myEngine);
        myCar.showCar();

        // Set Car to null
        myCar = null;
        System.out.println("\nCar removed, but engine still exists:");

        // Engine can still be accessed
        myEngine.showEngine();
    }
}

public class ComputerCompositionDemo {

    // Processor class
    static class Processor {
        private String model;

        public Processor(String model) {
            this.model = model;
        }

        public void showProcessor() {
            System.out.println("Processor model: " + model);
        }
    }

    // Computer class
    static class Computer {
        private Processor processor;

        public Computer(String processorModel) {
            // Computer creates its own Processor internally
            processor = new Processor(processorModel);
        }

        public void showComputer() {
            System.out.println("Computer has:");
            processor.showProcessor();
        }
    }

    // Main method
    public static void main(String[] args) {
        // Only create a Computer object
        Computer myComputer = new Computer("Intel i7");

        myComputer.showComputer();

        // You cannot create or access Processor directly here
        // Processor p = new Processor("Intel i9"); // This is not allowed by task requirement
    }
}

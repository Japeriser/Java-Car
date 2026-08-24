public class JavaCar {
    private String model;
    private Engine engine;
    public JavaCar(String model, int horsepower) {
        this.model = model;
        this.engine = new Engine(horsepower);
    }
    public void startCar() {
        System.out.printf("Car: %s(%dhp) is starting ...%n", model, engine.horsepower);
        engine.start();
    }
    public String toString() {
        return String.format("%s(Engine:%dhp)", model, engine.horsepower);
    }
    class Engine {
        private int horsepower;
        public Engine(int horsepower) {
            this.horsepower = horsepower;
        }
        public void start() {
            System.out.printf("Engine: (%s) with %d hp started.%n", model, horsepower);
        }
        public String toString() {
            return String.format("Engine:%dhp", horsepower);
        }
    }

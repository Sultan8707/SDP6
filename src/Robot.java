public class Robot {


    private MovementStrategy strategy;
    private final String name;


    public Robot(String name) {
        this.name = name;
    }


    public void performMove() {
        if (strategy == null) {
            System.out.println(name + " has no movement strategy assigned.");
            return;
        }
        System.out.print(name + ": ");
        strategy.move();
    }


    public void setStrategy(MovementStrategy strategy) {
        this.strategy = strategy;
        System.out.println(name + " strategy set to " + strategy.getClass().getSimpleName());
    }
}
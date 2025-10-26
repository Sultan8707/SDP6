import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Robot r = new Robot("SultanBot");

        r.setStrategy(new WalkStrategy());
        r.performMove();

        r.setStrategy(new DriveStrategy());
        r.performMove();

        r.setStrategy(new FlyStrategy());
        r.performMove();

        r.setStrategy(new SwimStrategy());
        r.performMove();

        System.out.println("\nInteractive mode: choose environment (LAND, ROAD, AIR, WATER). Type EXIT to quit.");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Environment> ");
            String line = sc.nextLine().trim().toUpperCase();

            if (line.equals("EXIT")) break;

            try {
                Environment env = Environment.valueOf(line);
                applyStrategyForEnvironment(r, env);
                r.performMove();
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown environment. Valid: LAND, ROAD, AIR, WATER, or EXIT.");
            }
        }

        sc.close();
        System.out.println("Program finished.");
    }

    private static void applyStrategyForEnvironment(Robot r, Environment env) {
        switch (env) {
            case LAND:
                r.setStrategy(new WalkStrategy());
                break;
            case ROAD:
                r.setStrategy(new DriveStrategy());
                break;
            case AIR:
                r.setStrategy(new FlyStrategy());
                break;
            case WATER:
                r.setStrategy(new SwimStrategy());
                break;
            default:
                r.setStrategy(new WalkStrategy());
                break;
        }
    }
}

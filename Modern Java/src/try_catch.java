public class try_catch {
    static void main() {
        try {
            String fuelRemainingText = "157";
            int actualFuel = Integer.parseInt(fuelRemainingText);
            System.out.println(actualFuel);
        }catch (NumberFormatException exception)
        {
            System.out.println("mission failed "+exception.getMessage());
        }
}}

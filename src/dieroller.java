import java.util.Random;

public class dieroller {
    public static void main(String[] args) {
        Random rand = new Random();
        int rollNumber = 1;
        int die1, die2, die3, sum;

        // Print header
        System.out.printf("%-6s %-5s %-5s %-5s %-5s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
        System.out.println("------------------------------------");

        // Loop until a triple is rolled
        while (true) {
            die1 = rand.nextInt(6) + 1; // 1 to 6
            die2 = rand.nextInt(6) + 1;
            die3 = rand.nextInt(6) + 1;
            sum = die1 + die2 + die3;

            // Print this roll
            System.out.printf("%-6d %-5d %-5d %-5d %-5d%n", rollNumber, die1, die2, die3, sum);
            rollNumber++;

            // Check for triple
            if (die1 == die2 && die2 == die3) {
                break;
            }
        }
    }
}

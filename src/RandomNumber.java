public class RandomNumber {
    public static void main(String[] args) {

        // Generate a random number between 1 and 100
        int randomNumber = (int)(Math.random() * 100) + 1;
        System.out.println("A random number between 1 and 100 has been generated.");

        // Display the generated number
        System.out.println("The generated number is: " + randomNumber);

        // Check if the number is even or odd using modulo
        if (randomNumber % 2 == 0) {
            System.out.println("The number is EVEN!.");
        } else {
            System.out.println("The number is ODD!.");
        }
    }
}


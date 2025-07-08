import java.util.Random;

public class RandomNumber {

    // Function to generate a random integer between 0 (inclusive) and 100 (inclusive)
    public static int getRandomNumber() {
        Random random = new Random();
        // nextInt(bound) generates a number between 0 (inclusive) and bound (exclusive)
        // So, we use 101 to make the upper limit 100 inclusive.
        return random.nextInt(101);
    }

    public static void main(String[] args) {
        // Example usage:
        int randomNumber = getRandomNumber();
        System.out.println("Random number between 0 and 100: " + randomNumber);
    }
}

/*
To compile and run this Java file:
1. Save the code in a file named RandomNumber.java.
2. Open a terminal or command prompt.
3. Navigate to the directory where you saved the file.
4. Compile the Java code:
   javac RandomNumber.java
5. Run the compiled code:
   java RandomNumber
*/

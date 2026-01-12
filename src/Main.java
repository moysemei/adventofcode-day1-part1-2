import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File myObj = new File("src/input.txt");
        int pos = 50;
        int countZero = 0;

        // try-with-resources: Scanner will be closed automatically
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {

                String data = myReader.nextLine();
                char letter = data.charAt(0);
                String numberStr = data.substring(1);
                int number = Integer.parseInt(numberStr);

                int delta;

                if (letter == 'L') {
                    delta = number * -1;
                } else {
                    delta = number;
                }

                pos = pos + delta;

                while (pos < 0) {
                    pos += 100;
                }
                while (pos > 99) {
                    pos -= 100;
                }

                if (pos == 0) {
                    countZero++;
                }


            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        System.out.println(countZero);
    }
}

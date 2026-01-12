import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File myObj = new File("src/input.txt");
        int pos = 50;
        int countZero = 0;

        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {

                String data = myReader.nextLine();
                char letter = data.charAt(0);
                String numberStr = data.substring(1);
                int number = Integer.parseInt(numberStr);

                int crossings = 0;

                if (letter == 'R') {
                    int t;

                    if (pos == 0) {
                        t = 100;
                    } else {
                        t = 100 - pos;
                    }

                    if (number >= t) {
                        crossings = 1 + (number - t) / 100;
                    }

                } else { // letter == 'L'
                    int t;

                    if (pos == 0) {
                        t = 100;
                    } else {
                        t = pos;
                    }

                    if (number >= t) {
                        crossings = 1 + (number - t) / 100;
                    }
                }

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

                countZero += crossings;

            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        System.out.println(countZero);
    }
}

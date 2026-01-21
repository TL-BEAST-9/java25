package mypkg;

import java.io.FileWriter;

public class OddEven {
    public static void main(String[] args) {
        try 
        {
            // Step 1: Get space-separated numbers as input
            String input = Util.sInput("Enter numbers (space-separated):");

            if (input == null || input.trim().isEmpty()) {
                Util.display("No input provided.");
                return;
            }

            // Step 2: Process input
            String[] parts = input.trim().split("\\s+");
            FileWriter oddWriter = new FileWriter("odd.tat");
            FileWriter evenWriter = new FileWriter("even.tat");

            for (String part : parts) {
                try {
                    int number = Integer.parseInt(part);
                    if (number % 2 == 0) {
                        evenWriter.write(number + "\n");
                    } else {
                        oddWriter.write(number + "\n");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number skipped: " + part);
                }
            }
            oddWriter.close();
            evenWriter.close();
        } 
        catch (Exception e) {}
    }
}

import java.util.*;
import javax.swing.*;

public class String4 {
    public static void main(String[] args) {
        String[] cities = new String[5];
        for (int i = 0; i < cities.length; i++) {
            cities[i] = JOptionPane.showInputDialog(null, "City Name");
            JOptionPane.showMessageDialog(null, "Cities entered so far: " + Arrays.toString(cities));
        }

        String searchCity = JOptionPane.showInputDialog(null, "Search City Name");
        boolean found = false;
        for (String city : cities) {
            if (city.equals(searchCity)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
    }
}
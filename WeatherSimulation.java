import java.time.LocalDate;
import java.util.Random;

/**
 * WEATHER SIMULATOR
 * Creative Version Assignment
 * Author: Kelvin Ngeno
 * Course: AIT 502
 * Date: 2025-09-15
 * Simulates daily weather conditions with random temperature and humidity. Computes comfort index and classifies days as Comfortable or Uncomfortable and then displays results in a professional table.
 */
public class WeatherSimulation {
    public static void main(String[] args) {
        // Header
        String today = LocalDate.now().toString();
        System.out.println("WEATHER SIMULATOR by Kelvin Ngeno on " + today);
        System.out.println();

        // Number of simulations (days)
        int days = 10;
        Random rand = new Random();

        // Aggregated values
        double totalTemp = 0;
        double totalHumidity = 0;
        int comfortableCount = 0;
        int uncomfortableCount = 0;

        // Print table header
        System.out.printf("%-5s %-10s %-12s %-14s %-15s%n",
                "Day", "Temp(°C)", "Humidity(%)", "ComfortIndex", "Condition");
        System.out.println("---------------------------------------------------------------");

        for (int day = 1; day <= days; day++) {
            // Independent variables
            int temperature = rand.nextInt(51) - 10; // -10 to 40 °C
            int humidity = rand.nextInt(101);        // 0 to 100 %

            // Dependent variables
            double comfortIndex = temperature - (humidity / 10.0);
            String condition;
            if (comfortIndex >= 15) {
                condition = "Comfortable";
            } else {
                condition = "Uncomfortable";
            }
            // Update totals
            totalTemp += temperature;
            totalHumidity += humidity;
            if (condition.equals("Comfortable")) {
                comfortableCount++;
            } else {
                uncomfortableCount++;
            }

            // Print row
            System.out.printf("%-5d %-10d %-12d %-14.1f %-15s%n",
                    day, temperature, humidity, comfortIndex, condition);
        }

        // Print summary
        System.out.println("---------------------------------------------------------------");
        double avgTemp = totalTemp / days;
        double avgHumidity = totalHumidity / days;
        double comfortablePct = (comfortableCount * 100.0) / days;
        double uncomfortablePct = (uncomfortableCount * 100.0) / days;

        System.out.printf("Average Temp: %.1f °C%n", avgTemp);
        System.out.printf("Average Humidity: %.1f %% %n", avgHumidity);
        System.out.printf("Comfortable Days: %.1f %% %n", comfortablePct);
        System.out.printf("Uncomfortable Days: %.1f %% %n", uncomfortablePct);
    }
}
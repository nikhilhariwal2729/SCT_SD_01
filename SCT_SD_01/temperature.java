import java.util.Scanner;

public class temperature {

    // Convert Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    // Convert Celsius to Kelvin
    public static double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    // Convert Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    // Convert Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double f) {
        return (f - 32) * 5 / 9 + 273.15;
    }

    // Convert Kelvin to Celsius
    public static double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    // Convert Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double k) {
        return (k - 273.15) * 9 / 5 + 32;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Temperature Converter");
        System.out.println("---------------------");
        System.out.println("Select the input temperature scale:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");
        System.out.print("Enter choice (1-3): ");
        int inputScale = scanner.nextInt();

        System.out.print("Enter the temperature value: ");
        double inputTemp = scanner.nextDouble();

        System.out.println("Select the output temperature scale:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");
        System.out.print("Enter choice (1-3): ");
        int outputScale = scanner.nextInt();

        double outputTemp = 0.0;

        if (inputScale == outputScale) {
            outputTemp = inputTemp;
        } else {
            switch (inputScale) {
                case 1: // Celsius
                    if (outputScale == 2) {
                        outputTemp = celsiusToFahrenheit(inputTemp);
                    } else if (outputScale == 3) {
                        outputTemp = celsiusToKelvin(inputTemp);
                    }
                    break;
                case 2: // Fahrenheit
                    if (outputScale == 1) {
                        outputTemp = fahrenheitToCelsius(inputTemp);
                    } else if (outputScale == 3) {
                        outputTemp = fahrenheitToKelvin(inputTemp);
                    }
                    break;
                case 3: // Kelvin
                    if (outputScale == 1) {
                        outputTemp = kelvinToCelsius(inputTemp);
                    } else if (outputScale == 2) {
                        outputTemp = kelvinToFahrenheit(inputTemp);
                    }
                    break;
                default:
                    System.out.println("Invalid input scale selected.");
                    System.exit(1);
            }
        }

        String[] scaleNames = {"Celsius", "Fahrenheit", "Kelvin"};
        System.out.printf("%.2f %s is equal to %.2f %s.%n", inputTemp, scaleNames[inputScale - 1], outputTemp, scaleNames[outputScale - 1]);

        scanner.close();
    }
}
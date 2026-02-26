package encaptulation;
/*
  2️⃣ Temperature Validator 🌡

Create class Temperature

private celsius

setter should allow only -100 to 100

getter returns value

Edge case:
What happens if invalid value is given?
*/

class Temperature {
 // Private Variable
 private double celsius;

 // Create Setter Method
 public void setCelsius(double c) {
  if (c >= -100 && c <= 100) {
   this.celsius = c;
  } else {
   throw new IllegalArgumentException(
     "Temperature must be between -100 and 100");
  }
 }

 // Create Getter Method
 public double getCelsius() {
  return celsius;
 }
}

public class TemperatureValidator {
 // Main method
 public static void main(String[] args) {
  // Create an Object
  Temperature tempObj = new Temperature();
  tempObj.setCelsius(100.0); // set the value in set method
  System.out.println("Celsius degree is " + tempObj.getCelsius());// print the value in get method
 }
}

package object;
//Car Start class
class CarStart{
  public String start(String x){
    return x+" is Started";
  }
}

// Main class
public class Car {
 public static void main(String[] args) {
  String x = "Car";
 CarStart carStartObj = new CarStart();
 String result = carStartObj.start(x);
  System.out.println(result);
 }
}

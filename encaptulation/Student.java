package encaptulation;

class StudentMarks {
  // Step 1 : Private Variable (data hiding)
  private int marks;

  // Step 2: Create Setter Method
  public void setMarks(int m) {
    if (m >= 0 && m <= 100) {
      marks = m;
    } else {
      System.out.println("Please wait Marks will be updated");
    }
  }

  // Step 3: Create Getter Method
  public int getMarks() {
    return marks;
  }
}

public class Student {
  public static void main(String[] args) {
    StudentMarks obj = new StudentMarks();
    obj.setMarks(20);
    System.out.println("Marks is " + obj.getMarks());
  }
}

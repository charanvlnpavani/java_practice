package encaptulation;

/*
 1️⃣ Employee Salary Control
🎯 Problem

Create a class Employee

private salary

setter should reject negative salary

getter returns salary

👉 Test:

Set salary = 50000

Set salary = -2000
 */

class Employee {
 // Step 1: Private Variable
 private int Salary;

 // Step 2: Create Setter Method
 public void setSalary(int m) {
  if (0 <= m) {
   Salary = m;
  } else {
   System.out.println("Negative value is not allowed");
  }
 }

 // Step 3: Create Getter Method
 public int getSalary() {
  return Salary;
 }

}

public class EmployeeControlSalary {
 public static void main(String[] args) {
  Employee employeeObj = new Employee();
  employeeObj.setSalary(3000);
  System.out.println("My salary is " + employeeObj.getSalary());
 }

}

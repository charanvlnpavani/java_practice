package object;
class EmpleeDetails{
 String name;
 int age;
  EmpleeDetails(String n, int a){
    this.name = n;
    this.age = a;
  }
  public String personalDetails(String n, int a){
   String details = "My name is "+n+". My age is "+a;
   return details; 
  }
}

public class Empleyee {
 public static void main(String[] args) {
  String name = "charan";
  int age = 23;
  EmpleeDetails empleeDetailsObj = new EmpleeDetails(name, age);
   String result = empleeDetailsObj.personalDetails(name, age);
   System.out.println(result);
 }
 
}

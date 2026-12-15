import java.util.*;
enum Result { PASS, FAIL, ABSENT }
class Student {
String usn, name;
Integer marks;
Result status;
void accept(Scanner sc) {
System.out.print("Enter USN and Name: ");
usn = sc.next();
name = sc.next();
System.out.print("Enter Marks: ");
marks = sc.nextInt(); if (marks == -1)
status = Result.ABSENT;
else if (marks >= 40)
status = Result.PASS;
else
status = Result.FAIL;
}
void display() {
int m = marks; 
System.out.println(usn + " " + name + " " + m + " " + status);
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Student s = new Student();
s.accept(sc);
s.display();
}
}
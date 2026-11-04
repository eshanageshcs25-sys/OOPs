package com.studyopedia;
import java.util.scanner;
class Student{
private String usn;
private String name;
public void acceptDetails(scanner sc){
while(true){
system.out.print("Enter usn(max 10 characters):");
usn=sc.nextline();
if(usn.length()>0&&usn.length()<=10){
break;
}
else{
system.out.println("Invalid! USN must b 1 to 10 charecters long.try again.");
}
}
while(true){
System.out.print("Enter Name:");
name=sc.nextline();
if(name.marches("[a-zA_Z]+")){
break;
}else{
System.out.println("Invaid! Name must contain alphabets.Try again.");
}
}
}
public static void main(String[] args){
Scanner sc= new Scanner(system.in);
System.out.print("Enter number of students:");
int n=Integer.parseInt(sc.nextline());
Student[]students=new Student[n];
for(int i=0;i<n;i++){
Students
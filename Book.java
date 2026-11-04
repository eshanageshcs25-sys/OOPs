class Book{
String title;
int bookid;
String author;
double price;
static int totalbooks;
Book(int i,String t,String a,double p){
bookid=i;
title=t;
author=a;
price=p;
totalbooks+=1;
}
void display(){
System.out.println("Book ID:"+bookid);
System.out.println("Book title:"+title);
System.out.println("book author:"+author);
System.out.println("book price:"+price);
}
void search(int i){
if (bookid==i)
display();
else
System.out.println("Not a valid book");
}
void search(String t){
if(title.equalsIgnoreCase(t))
display();
else
System.out.println("title not found");
}
void compare(Book b){
if(price>b.price)
System.out.println(title+"is costly");
else
System.out.println(b.title+" is more costly");
}
static void total(){
System.out.println("the total books are:"+totalbooks);
}
}
class Main{
public static void main(String[] args){
Book b1=new Book(1,"ABC","XYZ",220);
Book b2=new Book(2,"DEF","TUV",300);


b1.display();
b2.display();
b1.search(1);
b1.search("ABC");
b2.search("DEF");

b1.compare(b2);
Book.total();
}
}

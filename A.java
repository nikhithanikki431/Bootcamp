class A
{
void show(){
System.out.println("parent class");
}
}
class B extends A{
void show(){
System.out.println("child class");
}
}
class Demo{
public static void main(String []args)
{
A d1=new A();
B d2=new B();
d1.show();
d2.show();
}
}

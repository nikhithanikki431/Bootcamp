class Method1 
{
public show(){
System.out.println("Method with no parameter");
}
public show(String name){
System.out.println("Name is"+ name);
}
public show(int roll){
System.out.println("roll is"+ roll);
}
public show(double age){
System.out.println("age is"+ age);
}
public static void main(String []args)
{
Method1 d1=new Method1();
d1=new show(" Nicky");
d1=new show( 23310523);
d1=new show( 18);
d1=new show( 18.5);
}
}

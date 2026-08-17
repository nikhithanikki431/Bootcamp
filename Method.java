class Method 
{
void show(){
System.out.println("Method with no parameter");
}
void show(String name){
System.out.println("Name is"+ name);
}
void show(int roll){
System.out.println("roll is"+ roll);
}
void show(int age){
System.out.println("age is"+ age);
}
public static void main(String []args)
{
Method d1=new Method();
d1=new show(" Nicky");
d1=new show( 23310523);
d1=new show( 18);
}
}

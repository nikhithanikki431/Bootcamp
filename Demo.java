class Demo
{
public Demo(){
System.out.println("This is Constructor");
}
public Demo(String name){
System.out.println("Name is"+ name);
}
public Demo(int roll){
System.out.println("roll is"+ roll);
}
public static void main(String []args)
{ 
Demo d1=new Demo();
Demo d2=new Demo(" Nicky");
Demo d3=new Demo(" 23310523");
}
}
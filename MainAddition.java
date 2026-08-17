class MainAddition
{
public static void main(String []args)
{ 
int n1=Integer.parseInt(args[0]);
int n2=Integer.parseInt(args[1]);
Addition ob=new Addition();
ob.setOne(n1);
ob.setTwo(n2);
AdditionController ac=new AdditionController();
ac.add(ob);
System.out.println("n1="+ob.getOne());
System.out.println("n2="+ob.getTwo());
System.out.println("sum="+ob.getSum());
}
}


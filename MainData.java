class Data{
	static int a=10;
	void printData(){
	   System.out.println(a);
	}
	static void showData(){
	Data m=new Data();
	    System.out.println(m.a);
	}
}


class MainData{
public static void main(String []args)
{
	Data obj=new Data();
	obj.printData();
	Data.showData();
	}
}

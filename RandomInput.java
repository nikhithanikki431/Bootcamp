import java.util.Random;
class RandomInput{
public static void main(String[]args) {
Random r=new Random();
int a=r.nextInt();
int b=r.nextInt(10);
int c=r.nextInt() % 9;
System.out.println(a+" " +b+ " "+c);
}
}
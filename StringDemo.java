class StringDemo{
public static void main(String[] args) 
{
String str1="Hello";
String str2="Hello";
System.out.println(str1.hashCode());
System.out.println(str2.hashCode());
if(str1==str2)System.out.println("equal");
else System.out.println("not equal");
str2="Welcome";
System.out.println(str2.hashCode());

if(str1==str2)System.out.println("equal");
else System.out.println("not equal");

String str3=new String("Hello");
System.out.println(str3);
if(str1==str3)System.out.println("equal");
else System.out.println("not equal");

String str4=new String(str3);
System.out.println(str4);
System.out.println(str3.hashCode());
System.out.println(str4.hashCode());

char[] ar= {'H','e','l','l','o','\0','w','o'};
String str5=new String(ar);

System.out.println(str5.length());

String s1=" balaji ";
s1=(s1.toUpperCase());
String s2=" INSTITUTE ";
System.out.println(s2.toLowerCase());
String s3="NIKHITHA";
System.out.println(s3.toLowerCase());
String s4="nicky";
System.out.println(s4.toLowerCase());

String s5=s1+s2+" OF TECHNOLOGY ";
System.out.println((s5));

int pos=s5.indexOf("OF");
System.out.println(pos);

int position=s5.lastIndexOf("OF");
System.out.println(position);

}
}


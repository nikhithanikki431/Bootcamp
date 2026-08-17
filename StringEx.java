class StringEx{
public static void main(String[] args) 
{
String s1="abcd",s2="aBcd";
int result=s1.compareToIgnoreCase(s2);
if(result>0)
System.out.println("s1>s2");
else if(result<0)
System.out.println("s1<s2");
else
System.out.println("s1=s2");


boolean r=s1.equalsIgnoreCase(s2);
if(r) 
System.out.println("s1==s2");
else
System.out.println("s1!=s2");

String s="Hello I am a Java Programmer";
String search="Java";
if(s.contains(search))
System.out.println("Yes found");
else 
System.out.println("Not found");

String p="BALAJI";
String re= p.replace('A','a');
System.out.println(re);

String b="Balaji1234";
String v=b.replaceAll("[0-9]","*");
System.out.println(v);

String b1="balaji12345";
String v1=b.replaceAll("[aeiou]","*");
System.out.println(v1);

String b2="balaji12345";
String v2=b.replaceAll("[a-z]","*");
System.out.println(v2);

String b3="balaji12345";
String v3=b1.replaceAll("[a-z]","*");
System.out.println(v3);

String ss="Welcome to java coding";
char[] cA= new char[ss.length()];
cA=ss.toCharArray();
for(char c: cA){
System.out.print(c+"");
}


}
}



public class test3{
public static void main (string args[])
{
int a[]{5,10}
try{
int b=a[2]/a[0];
}

catch("arthametic exception e")
{
system.out.println("divided zero");
}
catch("arrayindexof bound exception e")
{
system.out.println("array index error");
}
catch("number format index")
{
system.out.println("number format error");
}
system.out.println("after try catch block"); 
}
}
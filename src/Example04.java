/**
 *构造方法
 *有参构造和无参构造
 */
class Student04{
    private String name;
    private int age;
    public Student04(String n,int a){
        name=n;
        age=a;
        System.out.println("调用了有参构造方法");
    }
    public void read()
    {
        System.out.println("大家好我是"+name+"今年"+age+"岁");
    }
}
public class Example04 {
    public static void main(String[] args) {
        Student04 stu=new Student04("杨端",19);
        stu.read();
    }

}

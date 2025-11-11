/**
 * 对象的引用传递
 * 实际上的引用传递，就是将一个堆内容的空间的使用权分配给多个栈内存空间使用
 * 每个栈空间都能修改堆内存空间的内容
 */
class Student02{
    String name;
    int age;
    void read(){
        System.out.println("大家好我是"+name+"今年"+age+"岁");
    }
}

public class Example02 {
    public static void main(String[] args) {
        Student02 stu1=new Student02();
        Student02 stu2=null;
        stu2=stu1;
        stu1.name="杨端";
        stu1.age=19;
        stu2.age=20;
        stu1.read();
        stu2.read();
    }
}

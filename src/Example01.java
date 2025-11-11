/**
 * 学习对象的属性和方法的访问
 */
class  Student01{
    String name;
    void read(){
        System.out.println("大家好，我是"+name);
    }
}

public class Example01 {
    public static void main(String[] args) {
        Student01 stu1=new Student01();
        Student01 stu2=new Student01();
        stu1.name="杨端";
        stu1.read();
        stu2.name="柳若";
        stu2.read();
    }
}

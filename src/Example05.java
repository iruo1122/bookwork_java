/**
 * this关键字
 */

class Student05{
    private String name;
    private int age;
    public Student05(String name,int age){
        this.name=name;
        this.age=age;
    }
    public String read(){
        return "大家好我是"+name+"今年"+age+"岁";
    }
}
public class Example05 {
    public static void main(String[] args) {
        Student05 stu=new Student05("杨端",19);
        System.out.println(stu.read());
    }

}

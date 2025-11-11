/**
 * 封装的必要性
 * 被private修饰的属性，就需要用到getter和setter方法
 * 这时的初始化的方式也要改变，要用到set方法
 */
class Student03{
    private String name;
    private int age;
    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age) {
        if(age<0){
            System.out.println("您输入的年龄有误！");
        }else{
            this.age = age;
        }
    }
    public void read(){
        System.out.println("大家好我是"+name+"今年"+age+"岁");
    }
}

public class Example03 {
    public static void main(String[] args) {
        Student03 stu=new Student03();
        stu.setName("杨端");
        stu.setAge(-19);
        stu.read();
    }
}

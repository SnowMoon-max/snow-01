

class Student
{
    private String name;
    private int age;

    //无参构造
    public Student()
    {

    }
    //全参构造
    public Student(String name,int age)
    {
        this.name = name;
        this.age = age;
    }
    //get方法
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
    //set方法
    public void setName(String name)
    {
        this.name = name;
    }
    public void setAge(int age)
    {
        this.age = age;
    }

    public void  printInfo()
    {
        System.out.println("该学生的姓名是" + name + "  该学生的年龄是" + age) ;
    }
    
}

class StudentManager
{
    //方法A 修改传入学生对象的姓名和年龄
    public void modifyStudent(Student s,String newName,int newAge)
    {
        s.setName(newName);
        s.setAge(newAge);
    }
    //方法B 交换两个Student对象的内容
    public void swapContents(Student s1,Student s2)
    {
        String tempName = s1.getName();
        int tempAge = s1.getAge();

        s1.setName(s2.getName());
        s1.setAge(s2.getAge());

        s2.setName(tempName);
        s2.setAge(tempAge);
    }

}
public class ktpTest5
{
    public static void main(String[] args)
    {
        Student s1 = new Student("胡图图",5);
        Student s2 = new Student("健康哥哥",25);

        StudentManager m = new StudentManager();
        //打印修改前的信息
        System.out.println("s1修改前");
        s1.printInfo();
        //打印修改后的信息
        System.out.println("s1修改后");
        m.modifyStudent(s1,"熊二",8);
        s1.printInfo();

        System.out.println("------------");

        //方法2交换两学生信息
            //交换前打印信息
        System.out.println("两学生交换前");
        s1.printInfo();
        s2.printInfo();
            //交换后打印信息
        m.swapContents(s1, s2);
        System.out.println("两学生交换后");
        s2.printInfo();
        
    }
    
}
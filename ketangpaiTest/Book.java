
//ktpTest4

public class Book
{
    private String title;
    private String author;
    private int pageCount;

    public Book(String title,String author)
    {
        this.title = title;
        this.author = author;
        this.pageCount = 0;//默认值
    }
    public Book(String title,String author,int pageCount)
    {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
    }
    //打印书籍信息
    public static void printBoonInfo(Book x)
    {
        System.out.println("该书籍的标题为" + x.title);
        System.out.println("该书籍的作者是" + x.author);
        System.out.println("该书籍一共有" + x.pageCount + "页");
    }
    //更新书籍页数信息
    public static void updatePageCount(Book x,int page)
    {
        x.pageCount = page;
    }
    //方法1：接受一个Book对象，将当前Book对象的信息与传入的对象信息交换
    public void swapBookInfo(Book x)
    {
        //保存信息
        String swaptitle = this.title;
        String swapauthor = this.author;
        int swappageCount = this.pageCount;

        //交换信息
        this.title = x.title;
        this.author = x.author;
        this.pageCount = x.pageCount;

        x.title = swaptitle;
        x.author = swapauthor;
        x.pageCount = swappageCount;
    }
    //方法2：接受2个Book对象，将传入的2者信息交换
    public static void swapBookInfo(Book x,Book y)
    {
        //保存信息
        String swaptitle = y.title;
        String swapauthor = y.author;
        int swappageCount = y.pageCount;

        //交换信息
        y.title = x.title;
        y.author = x.author;
        y.pageCount = x.pageCount;

        x.title = swaptitle;
        x.author = swapauthor;
        x.pageCount = swappageCount;
    }

    public static void main(String[] args)
    {
        Book bookFirst = new Book("Java","xxx",111);
        Book bookSecond = new Book("C++","yyy");
        Book bookThird = new Book("python","zzz",333);
        //调用打印功能
        System.out.println("---调用打印功能---");
        printBoonInfo(bookFirst);
        printBoonInfo(bookSecond);
        printBoonInfo(bookThird);
        //调用更新书籍页数信息功能
        System.out.println("---调用更新书籍页数功能---");
        updatePageCount(bookSecond, 222);
        printBoonInfo(bookSecond);
        //调用书籍交换信息功能
        //方法1：没+static属于对象 需要用  对象.方法名  调用
        System.out.println("---调用书籍交换信息方法1---");
        bookFirst.swapBookInfo(bookThird);
        printBoonInfo(bookFirst);
        printBoonInfo(bookThird);
        //方法2：+static 属于类 直接调用
        System.out.println("----调用书籍交换信息方法2--");
        swapBookInfo(bookSecond, bookThird);
        printBoonInfo(bookSecond);
        printBoonInfo(bookThird);
    }
}
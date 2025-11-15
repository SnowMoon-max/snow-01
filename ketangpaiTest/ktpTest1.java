import java.util.Random;
import java.util.Scanner;
public class ktpTest1
{
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String []args)
    {
        System.out.println("请输入您猜的数字");

        Random random = new Random();
        //x = min + random.NextInt(max - min + 1)
        int num = 1 + random.nextInt(100);
        System.out.println(num);
        Scanner scanner  = new Scanner(System.in);
        
        int i = 1;
        while(i == 1)
        {
            int x = scanner.nextInt();
            if(x > num)
            {
                System.out.println("您猜的偏大了！");
            }
            else if( x == num)
            {
                System.out.println("恭喜您猜对了！");
                break;
            }
            else
            {
                System.out.println("您猜的偏小了！");
            }
        }
        
        scanner.close();
    }

}

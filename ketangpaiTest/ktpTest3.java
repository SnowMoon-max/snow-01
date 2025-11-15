import java.util.Scanner;
public class ktpTest3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入不定长二维数组的行数");
        int row = sc.nextInt();
        System.out.println("请输入您要查找的元素");
        int x = sc.nextInt();

        int a[][] = {
                        {1,2,3,4,5},
                        {2,3,4},
                        {7,5,8,9},
                        {11,45,78,90}
                    };

        // for(int i = 0 ; i < row ; i++)
        // {
        //     System.out.print("请输入第 " + (i + 1) + " 行元素（空格分隔）：");

        //     a[i] = new int[cols];

        //     // 字符串转整数存入数组
        //     for (int j = 0; j < cols; j++) {
        //         a[i][j] = Integer.parseInt(numStr[j]);
        //     }
        // }
       
        sc.close();
        for(int i = 0 ; i < a.length ; i++)
        {
            for(int j = 0 ; j < a[i].length ; j++)
            {
                if(a[i][j] == x)
                {
                    System.out.println("目标元素在第" + (i+1) + "行，第" + (j+1) + "列");
                }
            }
        }

    }
}
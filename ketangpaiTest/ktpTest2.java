import java.util.Scanner;

public class ktpTest2
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数组的行数、列数，以及数组的元素：");
        //输入阶段
        int m = sc.nextInt();
        int n = sc.nextInt();

        int a[][] = new int[m][n];
        for(int i = 0 ; i < m ;i++)
        {
            for(int j = 0 ; j < n ;j++)
            {
                a[i][j] = sc.nextInt(); 
            }
        }
        sc.close();
        //转置操作
        int [][]b = new int[n][m];
        for(int i = 0 ; i < m ; i++)
        {
            for(int j = 0 ; j < n ; j++)
            {
                b[j][i] = a[i][j];
            }
        }

        //输出
        for(int i = 0 ; i < m ; i++)
        {
            for(int element : b[i])//for each 循环输出
            {
                System.out.print(element + " ");
            }
            System.out.println();
        }

        System.out.println("-----------");
        
        for(int []rows : b)
        {
            for(int elements : rows)
            {
                System.out.print(elements + " ");
            }
            System.out.println();
        }

    }   
}
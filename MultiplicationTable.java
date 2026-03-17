import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int pro=0;
        for(int i=1;i<=10;i++)
        {
            pro=num*i;
            System.out.println(pro);
        }

    }
}

import java.util.Scanner;

public class SafeInputObj
{
    private Scanner pipe;

    public SafeInputObj()
    {
        pipe = new Scanner(System.in);
    }

    public SafeInputObj(Scanner scanner)
    {
        pipe = scanner;
    }

    public String getNonZeroLenString(String prompt)
    {
        String ret;
        do
        {
            System.out.print(prompt + ": ");
            ret = pipe.nextLine();
        } while (ret.isEmpty());
        return ret;
    }

    public int getRangedInt(String prompt, int low, int high)
    {
        int ret;
        do
        {
            System.out.print(prompt + ": ");
            while (!pipe.hasNextInt())
            {
                pipe.nextLine();
                System.out.print(prompt + ": ");
            }
            ret = pipe.nextInt();
            pipe.nextLine();
        } while (ret < low || ret > high);
        return ret;
    }

    public boolean getYNConfirm(String prompt)
    {
        System.out.print(prompt + " (Y/N): ");
        String response = pipe.nextLine();
        return response.equalsIgnoreCase("Y");
    }
}

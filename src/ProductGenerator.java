import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductGenerator
{
    public static void main(String[] args)
    {
        String ID;
        String name;
        String desc;
        double cost;
        String csvRec;
        boolean done = false;

        Scanner in = new Scanner(System.in);
        ArrayList<String> recs = new ArrayList<>();

        do
        {
            ID = SafeInput.getNonZeroLenString(in, "Enter the ID");
            name = SafeInput.getNonZeroLenString(in, "Enter the product name");
            desc = SafeInput.getNonZeroLenString(in, "Enter the description");
            cost = SafeInput.getDouble(in, "Enter the cost");

            csvRec = ID + ", " + name + ", " + desc + ", " + cost;
            recs.add(csvRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        }
        while (!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductData.txt");

        try
        {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : recs)
            {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }

            writer.close();
            System.out.println("Product data file written!");
        }
        catch (IOException e)
        {
            System.out.println("File write error.");
        }
    }
}

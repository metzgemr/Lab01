import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class PersonReader
{
    public static void main(String[] args)
    {

        ArrayList<Person> recs = new ArrayList<>();

        JFileChooser chooser = new JFileChooser();
        int choice = chooser.showOpenDialog(null);

        if (choice != JFileChooser.APPROVE_OPTION)
            return;

        Path file = chooser.getSelectedFile().toPath();

        System.out.printf("%-8s %-12s %-12s %-6s %-6s%n",
                "ID#", "First", "Last", "Title", "YOB");
        System.out.println("================================================");

        try
        {
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(Files.newInputStream(file)));

            String line;
            while ((line = reader.readLine()) != null)
            {
                String[] data = line.split(",");

                Person p = new Person(data[0], data[1], data[2], data[3], Integer.parseInt(data[4].trim()));


                recs.add(p);
            }

            for (int i = 0; i < recs.size(); i++){
                Person p = recs.get(i);
                System.out.printf("%-8s %-12s %-12s %-6s %-6s%n",
                        p.getID(),
                        p.getFirstName(),
                        p.getLastName(),
                        p.getTitle(),
                        p.getYOB());
        }

            reader.close();
        }
        catch (IOException e)
        {
            System.out.println("File read error.");
        }
    }
}

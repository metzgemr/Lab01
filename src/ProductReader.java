import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ProductReader
{
    public static void main(String[] args)
    {
                ArrayList<Product> recs = new ArrayList<>();

                JFileChooser chooser = new JFileChooser();
                int choice = chooser.showOpenDialog(null);

                if (choice != JFileChooser.APPROVE_OPTION)
                    return;

                Path file = chooser.getSelectedFile().toPath();

                System.out.printf("%-8s %-12s %-12s %-6s",
                        "ID#", "Name", "Desc", "Cost");
                System.out.println("================================================");

                try
                {
                    BufferedReader reader =
                            new BufferedReader(new InputStreamReader(Files.newInputStream(file)));

                    String line;
                    while ((line = reader.readLine()) != null)
                    {
                        String[] data = line.split(",");

                        Product p = new Product(data[0], data[1], data[2], Float.parseFloat(data[3].trim()));


                        recs.add(p);
                    }

                    for (int i = 0; i < recs.size(); i++){
                        Product p = recs.get(i);
                        System.out.printf("%-8s %-12s %-12s %-6f%n",
                                p.getID(),
                                p.getName(),
                                p.getDescription(),
                                p.getCost());
                    }

                    reader.close();
                }
                catch (IOException e)
                {
                    System.out.println("File read error.");
                }
            }
        }

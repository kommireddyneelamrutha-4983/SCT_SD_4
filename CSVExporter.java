import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVExporter {

    public static void export(List<Product> products) {
        try {
            FileWriter writer = new FileWriter("products.csv");

            writer.append("Name,Price,Rating\n");

            for (Product p : products) {
                writer.append(p.getName())
                        .append(",")
                        .append(p.getPrice())
                        .append(",")
                        .append(p.getRating())
                        .append("\n");
            }

            writer.close();
            System.out.println("CSV Exported!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

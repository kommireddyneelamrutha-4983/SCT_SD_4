import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ProductScraperGUI extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private ArrayList<Product> products;
    private JTextField urlField;
    private JLabel countLabel;

    public ProductScraperGUI() {

        setTitle("Product Scraper");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(18,18,18));

        // Top Panel
        JPanel topPanel = new JPanel(new GridLayout(3,1));
        topPanel.setBackground(new Color(18,18,18));

        JLabel title = new JLabel("PRODUCT SCRAPER", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel urlLabel = new JLabel("Website URL:");
        urlLabel.setForeground(Color.WHITE);

        JPanel urlPanel = new JPanel();
        urlPanel.setBackground(new Color(18,18,18));

        urlField = new JTextField(40);
        urlField.setText("https://books.toscrape.com/");

        urlPanel.add(urlLabel);
        urlPanel.add(urlField);

        countLabel = new JLabel("Total Products: 0", SwingConstants.CENTER);
        countLabel.setForeground(Color.CYAN);

        topPanel.add(title);
        topPanel.add(urlPanel);
        topPanel.add(countLabel);

        add(topPanel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Product Name");
        model.addColumn("Price");
        model.addColumn("Rating");

        table = new JTable(model);
        table.setRowHeight(28);
        table.setBackground(new Color(40,40,40));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(Color.BLACK);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(18,18,18));

        JButton fetch = new JButton("Fetch Products");
        JButton export = new JButton("Export CSV");

        fetch.setBackground(new Color(0,153,255));
        fetch.setForeground(Color.WHITE);

        export.setBackground(new Color(0,200,100));
        export.setForeground(Color.WHITE);

        buttonPanel.add(fetch);
        buttonPanel.add(export);

        add(buttonPanel, BorderLayout.SOUTH);

        fetch.addActionListener(e -> fetchProducts());
        export.addActionListener(e -> exportProducts());

        setVisible(true);
    }

    private void fetchProducts() {

        String url = urlField.getText().trim();

        model.setRowCount(0);

        products = WebScraper.scrapeProducts(url);

        for (Product p : products) {
            model.addRow(new Object[]{
                    p.getName(),
                    p.getPrice(),
                    p.getRating()
            });
        }

        countLabel.setText("Total Products: " + products.size());

        JOptionPane.showMessageDialog(this,
                "Products Fetched Successfully!");
    }

    private void exportProducts() {

        if (products == null || products.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Fetch products first!");
            return;
        }

        CSVExporter.export(products);

        JOptionPane.showMessageDialog(this,
                "CSV Exported!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProductScraperGUI::new);
    }
}

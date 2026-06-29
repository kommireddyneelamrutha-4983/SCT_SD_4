import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.util.ArrayList;

public class WebScraper {

    public static ArrayList<Product> scrapeProducts(String url) {

        ArrayList<Product> products = new ArrayList<>();

        try {
            Document doc = Jsoup.connect(url).get();

            Elements items = doc.select("article.product_pod");

            for (Element item : items) {

                String name = item.select("h3 a").attr("title");
                String price = item.select(".price_color").text();

                String ratingClass = item.select(".star-rating")
                        .attr("class");

                String rating = ratingClass.replace("star-rating", "").trim();
                rating = convertRating(rating);

                products.add(new Product(name, price, rating));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return products;
    }

    private static String convertRating(String rating) {
        switch (rating) {
            case "One": return "1";
            case "Two": return "2";
            case "Three": return "3";
            case "Four": return "4";
            case "Five": return "5";
            default: return rating;
        }
    }
}

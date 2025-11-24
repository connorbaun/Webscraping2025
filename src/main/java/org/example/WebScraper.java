package org.example;

import com.google.gson.JsonElement;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WebScraper {
    //code starts here

    private static final String USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0 Safari/537.36";

    public static void main(String[] args) {

        String url = "https://www.gamestop.com/on/demandware.store/Sites-gamestop-us-Site/default/Tile-GetProductsJSON?data=143259%2C428634%2C229025%2C424542%2C426037%2C431400%2C296955%2C428042%2C229049%2C909275%2C119149%2C147541&useTileImage=false";

        try {

            Document doc = Jsoup.connect(url)
                    .userAgent(USER_AGENT)
                    .header("Accept", "application/json, text/javascript, */*; q=0.01")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .header("Referer", "https://www.gamestop.com/")
                    .header("X-Requested-With", "XMLHttpRequest")
                    .ignoreContentType(true)
                    .timeout(15000)
                    .get();

            // Parse JSON text
            String json = doc.body().text();

            JsonObject root = JsonParser.parseString(json).getAsJsonObject();

            JsonObject products = root.getAsJsonObject("productsJSON");
            System.out.println("This JSON object has ALL the products contained within:");
            System.out.println(products.toString());
            JsonObject xbox = products.getAsJsonObject("143259");
            System.out.println(xbox);
            JsonElement name = xbox.get("name");
            System.out.println(name);



        } catch (Exception e) {
            System.out.println("Error scraping the site: " + e.getMessage());
        }
    }
}

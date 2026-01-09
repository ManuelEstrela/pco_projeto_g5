import warehouse.services.JsonService;
import warehouse.domain.products.Product;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

void main() {
    JsonService jsonService = new JsonService();
    
    try {
        // Create sample products
        Product product1 = new Product("1", "Laptop", 999.99, 10);
        Product product2 = new Product("2", "Mouse", 29.99, 50);
        List<Product> products = Arrays.asList(product1, product2);
        
        // Write single product to JSON
        jsonService.writeToFile(product1, "data/product.json");
        System.out.println("Single product written to JSON file");
        
        // Write list of products to JSON
        jsonService.writeToFile(products, "data/products.json");
        System.out.println("Product list written to JSON file");
        
        // Read single product from JSON
        Product readProduct = jsonService.readFromFile("data/product.json", Product.class);
        System.out.println("Read product: " + readProduct);
        
        // Read list of products from JSON using the list method
        List<Product> readProducts = jsonService.readListFromFile("data/products.json", Product.class);
        System.out.println("Read products: " + readProducts);
        
    } catch (IOException e) {
        System.err.println("Error working with JSON files: " + e.getMessage());
    }
}

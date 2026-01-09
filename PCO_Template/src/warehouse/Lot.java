package warehouse;
import warehouse.domain.products.Product;
import java.time.LocalDate;

public class Lot {

    private int lotcode;
    private Product product;
    private LocalDate manufactureDate;
    private LocalDate expirationDate;
    private int quantity;

    public Lot(int lotcode, Product product, LocalDate manufactureDate, LocalDate expirationDate, int quantity){
        this.lotcode = lotcode;
        this.product = product;
        this.manufactureDate = manufactureDate;
        this.expirationDate = expirationDate;
        this.quantity = quantity;

    }

    public int getLotcode() {
        return lotcode;
    }

    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    public Product getProduct() {
        return product;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setLotcode(int lotcode) {
        this.lotcode = lotcode;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

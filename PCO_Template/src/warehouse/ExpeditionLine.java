package warehouse;

import warehouse.domain.products.Product;

public class ExpeditionLine {

    private int id;
    private Expedition expedition;
    private Product product;
    private Lot lot;
    private int quantity;


    public int getId() {
        return id;
    }

    public Expedition getExpedition() {
        return expedition;
    }

    public Product getProduct() {
        return product;
    }

    public Lot getLot() {
        return lot;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setExpedition(Expedition expedition) {
        this.expedition = expedition;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setLot(Lot lot) {
        this.lot = lot;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}

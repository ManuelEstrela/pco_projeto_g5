package warehouse;

import warehouse.domain.products.Product;

public class OrderLine {

    private int id;
    private Order order;
    private Product product;
    private int quantity;


    public OrderLine(int id, Order order, Product product, int quantity){
        this.id = id;
        this.order = order;
        this.product = product;
        this.quantity = quantity;

    }
    public int getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}

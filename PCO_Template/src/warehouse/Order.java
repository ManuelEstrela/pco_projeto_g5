package warehouse;

import java.time.LocalDate;

public class Order {

    private int id;
    private LocalDate creationDate;
    private String state;
    private Store store;
    private LogisticsManager logisticsManager;
    private OrderLine orderLine;

public Order(int id, LocalDate creationDate, String state, Store store, LogisticsManager logisticsManager, OrderLine orderLine){
    this.id = id;
    this.creationDate = creationDate;
    this.state = state;
    this.store = store;
    this.logisticsManager = logisticsManager;
    this.orderLine = orderLine;
}

    public int getId() {
        return id;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public String getState() {
        return state;
    }

    public Store getStore() {
        return store;
    }

    public LogisticsManager getLogisticsManager() {
        return logisticsManager;
    }

    public OrderLine getOrderLine() {
        return orderLine;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public void setLogisticsManager(LogisticsManager logisticsManager) {
        this.logisticsManager = logisticsManager;
    }

    public void setOrderLine(OrderLine orderLine) {
        this.orderLine = orderLine;
    }


}

package warehouse;

import java.time.LocalDateTime;

public class Expedition {

    private int id;
    private LocalDateTime creationDate;
    private String state;
    private Store store;
    private Order order;
    private SelectionOperator selectionOperator;
    private ExpeditionLine expeditionLine;

    public Expedition(int id, LocalDateTime creationDate, String state, Store store, Order order, SelectionOperator selectionOperator, ExpeditionLine expeditionLine){
        this.id = id;
        this.creationDate = creationDate;
        this.state = state;
        this.store = store;
        this.order = order;
        this.selectionOperator = selectionOperator;
        this.expeditionLine = expeditionLine;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public String getState() {
        return state;
    }

    public Store getStore() {
        return store;
    }

    public Order getOrder() {
        return order;
    }

    public SelectionOperator getSelectionOperator() {
        return selectionOperator;
    }

    public ExpeditionLine getExpeditionLine() {
        return expeditionLine;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setSelectionOperator(SelectionOperator selectionOperator) {
        this.selectionOperator = selectionOperator;
    }

    public void setExpeditionLine(ExpeditionLine expeditionLine) {
        this.expeditionLine = expeditionLine;
    }

}

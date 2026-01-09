package warehouse;

public class Supplier {
    private int id;
    private String name;
    private LogisticsManager logisticsManager;

    public Supplier(){
        this.id = id;
        this.name = name;
        this.logisticsManager = logisticsManager;

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LogisticsManager getLogisticsManager() {
        return logisticsManager;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLogisticsManager(LogisticsManager logisticsManager) {
        this.logisticsManager = logisticsManager;
    }


}

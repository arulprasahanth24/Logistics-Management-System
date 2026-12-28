package logistics;

public class Warehouse {

    private int warehouseid;
    private String warehouseName;
    private String location;

    // Constructor
    public Warehouse(int warehouseid, String warehouseName, String location) {

        this.warehouseid = warehouseid;
        this.warehouseName = warehouseName;
        this.location = location;
    }

    public int getWarehouseid() {
        return warehouseid;
    }

    public void setWarehouseid(int warehouseid) {
        this.warehouseid = warehouseid;
    }

    public String getWarehousename() {
        return warehouseName;
    }

    public void setWarehousename(String warehousename) {
        this.warehouseName = warehousename;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
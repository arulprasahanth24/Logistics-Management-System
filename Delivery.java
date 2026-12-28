
package logistics;

public class Delivery {

    private int deliveryId;
    private int shipmentId;
    private int employeeId;
    private String assignedDate;
    private String deliveryDate;
    private String deliveryStatus;

    public Delivery(int deliveryId, int shipmentId,
                    int employeeId, String assignedDate,
                    String deliveryDate, String deliveryStatus) {

        this.deliveryId = deliveryId;
        this.shipmentId = shipmentId;
        this.employeeId = employeeId;
        this.assignedDate = assignedDate;
        this.deliveryDate = deliveryDate;
        this.deliveryStatus = deliveryStatus;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getAssignedDate() {
        return assignedDate;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }
}

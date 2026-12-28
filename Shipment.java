package logistics;

public class Shipment {

    private int shipmentId;
    private String trackingNumber;
    private int customerId;
    private Integer warehouseId;
    private String sourceAddress;
    private String destinationAddress;
    private String shipmentDate;
    private String deliveryStatus;
    private double shippingCharge;

    // Constructor
    public Shipment(int shipmentId, String trackingNumber,
            int customerId, Integer warehouseId,
            String sourceAddress, String destinationAddress,
            String shipmentDate, String deliveryStatus,
            double shippingCharge) {

        this.shipmentId = shipmentId;
        this.trackingNumber = trackingNumber;
        this.customerId = customerId;
        this.warehouseId = warehouseId;
        this.sourceAddress = sourceAddress;
        this.destinationAddress = destinationAddress;
        this.shipmentDate = shipmentDate;
        this.deliveryStatus = deliveryStatus;
        this.shippingCharge = shippingCharge;
    }

    // Getters and Setters

    public int getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public Integer getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Integer warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public void setDestinationAddress(String destinationAddress) {
        this.destinationAddress = destinationAddress;
    }

    public String getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(String shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public double getShippingCharge() {
        return shippingCharge;
    }

    public void setShippingCharge(double shippingCharge) {
        this.shippingCharge = shippingCharge;
    }
}
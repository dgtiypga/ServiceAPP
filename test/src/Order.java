public class Order {
    private int id;
    private String description;
    private double estimatedCost;
    private Client client;
    private Technician technician;
    private Status status;

    public Order(int id, String description, Client client) {
        this.id = id;
        this.description = description;
        this.client = client;

        this.estimatedCost = 0.0;
        this.status = Status.ACCEPTED;
    }


    public int getId() {
        return this.id;
    }
    public String getDescription() {
        return this.description;
    }
    public double getEstimatedCost() {
        return this.estimatedCost;
    }
    public Client getClient() {
        return this.client;
    }
    public Technician getTechnician() {
        return this.technician;
    }
    public Status getStatus() {
        return this.status;
    }
    //                  ______________________

    public void setDescription(String description) {
        this.description = description;
    }
    public void setEstimatedCost(double estimatedCost) {
        this.estimatedCost = estimatedCost;
    }
    public void setTechnician(Technician technician) {
        this.technician = technician;
    }
    public void setStatus(Status status) {
        this.status = status;
    }

}

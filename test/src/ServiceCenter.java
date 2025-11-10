import java.util.ArrayList;

public class ServiceCenter {
    private static int nextOrderId = 1;
    private ArrayList<Client> clients;
    private ArrayList<Technician> technicians;
    private ArrayList<Order> orders;

    public ServiceCenter() {
        this.clients = new ArrayList<Client>();
        this.technicians = new ArrayList<Technician>();
        this.orders = new ArrayList<Order>();
    }

    public void addClient(Client client) {
        this.clients.add(client);
        System.out.println("✅ Клиент " + client.getName() + " добавлен в систему ");
    }
    public void addTechnician(Technician technician) {
        this.technicians.add(technician);
        System.out.println("✅ Техник " + technician.getName() + " добавлен в систему ");
    }

    public Order addOrder(String description, Client client) {
        int newId = nextOrderId;
        nextOrderId++;
        Order newOrder = new Order(newId, description, client);
        this.orders.add(newOrder);

        System.out.println("✅ Заказ ID " + newId + " принят от клиента " + client.getName());

        return newOrder;
    }

}
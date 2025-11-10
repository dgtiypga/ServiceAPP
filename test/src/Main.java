import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        ServiceCenter center = new ServiceCenter();

        Client client1 = new Client(1, "Валентин", "558230027", "guseynaskerov2006@gmail.com");
        Client client2 = new Client(2, "Сергей", "559070060", "minecraftmin2018@gmail.com");
        center.addClient(client1);
        center.addClient(client2);

        Technician technician1 = new Technician(1, "Алексей", "Смартфоны");
        Technician technician2 = new Technician(2, "Григорий", "Ноутбуки");
        center.addTechnician(technician1);
        center.addTechnician(technician2);

        Order order1 = center.addOrder("Замена Экрана Iphone", client1);
        Order order2 = center.addOrder("Не включается ноутбук", client2);

        System.out.println("---Обновление заказов---");
        order1.setTechnician(technician1);
        order1.setEstimatedCost(1500.0);

        order2.setStatus(Status.IN_PROGRESS);

        System.out.println("Статус Заказа ID " + order2.getId() + " изменен на: " + order2.getStatus());
        System.out.println("Назначен техник заказу " + order1.getId() + ": " + order1.getTechnician().getName());


    }
}
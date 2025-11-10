public class Technician {
    private int id;
    private String name;
    private String specialization;

    public Technician(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    //          ГЕТТЕРЫ
    public int getId() {
        return this.id;
    }
    public String getName() {
        return this.name;
    }
    public String getSpecialization() {
        return this.specialization;
    }

    //          СЕТТЕРЫ

    public void setName(String name) {
        this.name = name;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }


}


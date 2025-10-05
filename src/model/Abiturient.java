package model;

public class Abiturient {
    private int id;
    private String surname;
    private String name;
    private String patronymic;
    private String address;
    private String phone;
    private double avgScore;

    public Abiturient(int id, String surname, String name, String patronymic,
                      String address, String phone, double avgScore) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.address = address;
        this.phone = phone;
        this.avgScore = avgScore;
    }

    // Getters
    public int getId() { return id; }
    public String getSurname() { return surname; }
    public String getName() { return name; }
    public String getPatronymic() { return patronymic; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public double getAvgScore() { return avgScore; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setName(String name) { this.name = name; }
    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAvgScore(double avgScore) { this.avgScore = avgScore; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s %s %s | Адреса: %s | Телефон: %s | Середній бал: %.2f",
                id, surname, name, patronymic, address, phone, avgScore);
    }
}
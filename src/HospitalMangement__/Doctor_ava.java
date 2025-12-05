package HospitalMangement__;

class Doctors {
    private int id;
    private String name;
    private String specialization;
    private boolean available;
    private String availableDate;
    private String availableTime;

    public Doctors(int id, String name, String specialization, boolean available, String availableDate, String availableTime) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.available = available;
        this.availableDate = availableDate;
        this.availableTime = availableTime;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(String availableDate) {
        this.availableDate = availableDate;
    }

    public String getAvailableTime() {
        return availableTime;
    }

    public void setAvailableTime(String availableTime) {
        this.availableTime = availableTime;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Specialization: " + specialization +
               ", Available: " + (available ? "Yes" : "No") +
               ", Date: " + availableDate + ", Time: " + availableTime;
    }
}

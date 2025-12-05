package HospitalMangement__;
class Patients{
    private int id;
    private String name;
    private int age;
    private String disease;
    private String address;

  
	public Patients(int id, String name, int age, String disease, String address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.address = address;
    }
	@Override
	public String toString() {
		return "Patients [id=" + id + ", name=" + name + ", age=" + age + ", disease=" + disease + ", address="
				+ address + "]";
	}
	public void displayInfo() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Address: " + address);
        System.out.println("----------------------------------");
    }
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getDisease() {
		// TODO Auto-generated method stub
		return disease;
	}
	

}
package bw.ac.bac.banking.model;
public class Customer {
    private long id;
    private String firstName, surname, address, contactInformation;
    private boolean employed;
    private String employerName, employerAddress;
    public Customer(long id, String firstName, String surname, String address, String contactInformation,
                    boolean employed, String employerName, String employerAddress) {
        this.id=id; this.firstName=firstName; this.surname=surname; this.address=address;
        this.contactInformation=contactInformation; this.employed=employed;
        this.employerName=employerName; this.employerAddress=employerAddress;
    }
    public Customer(String firstName, String surname, String address, String contactInformation,
                    boolean employed, String employerName, String employerAddress) {
        this(0,firstName,surname,address,contactInformation,employed,employerName,employerAddress);
    }
    public long getId(){return id;} public void setId(long id){this.id=id;}
    public String getFirstName(){return firstName;} public String getSurname(){return surname;}
    public String getAddress(){return address;} public String getContactInformation(){return contactInformation;}
    public boolean isEmployed(){return employed;} public String getEmployerName(){return employerName;}
    public String getEmployerAddress(){return employerAddress;}
    public String getFullName(){return firstName+" "+surname;}
}

public class Customer extends Person {
    private String frequentFlyerNumber;

    public Customer() {
        super();
        this.frequentFlyerNumber = "N/A";
    }

    public Customer(String name, Address address, String email, String phone, Account account, String frequentFlyerNumber) {
        super(name, address, email, phone, account);
        this.frequentFlyerNumber = frequentFlyerNumber;
    }

    public String getFrequentFlyerNumber() { return frequentFlyerNumber; }
}

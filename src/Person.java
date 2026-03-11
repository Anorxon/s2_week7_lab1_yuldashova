public class Person {
    private String name;
    private Address address;
    private String email;
    private String phone;
    private Account account;

    public Person(String name, Address address, String email, String phone, Account account) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }

    public Person() {
        this("Default Name", new Address(), "default@example.com", "0000000000", new Account("0000-0000", "Default Bank", AccountStatus.ACTIVE));
    }

    public String getName() { return name; }
    public Address getAddress() { return address; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Account getAccount() { return account; }
}

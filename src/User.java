public class User {
    private String name;
    private Account account;
    private String address;

    public User(String name, Account account, String address) {
        this.name = name;
        this.account = account;
        this.address = address;
    }

    public Account getAccount() {
        return this.account;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", account=" + account +
                ", address='" + address + '\'' +
                '}';
    }
}

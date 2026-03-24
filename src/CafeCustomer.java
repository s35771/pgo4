import java.util.Objects;

public class CafeCustomer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String email;

    public CafeCustomer(int customerId, String firstName, String lastName, String email) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getFullCustomerData() {
        return firstName + " " + lastName + " (" + email + ")";
    }

    @Override
    public String toString() {
        return "Customer #" + customerId + ": " + getFullCustomerData();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        CafeCustomer customer = (CafeCustomer) obj;
        return customerId == customer.customerId || Objects.equals(email, customer.email);
    }
}
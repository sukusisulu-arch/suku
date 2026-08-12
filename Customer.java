package atm;

/**
 * Customer represents a bank customer with account information.
 * FIXED: Enhanced validation and added better documentation
 */
public class Customer {

    private String customerId;
    private String fullName;
    private String phoneNumber;
    private Account account;
    
//==============================================================   
//Constructor
//==============================================================
    
    public Customer(
            String customerId,
            String fullName,
            String phoneNumber,
            Account account) {

        setCustomerId(customerId);
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
        setAccount(account);
    }
    
//==============================================================   
//Getters
//==============================================================
    
    public String getCustomerId() {
        return customerId;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public Account getAccount() {
        return account;
    }
    
//==============================================================   
//Setters
//==============================================================
    
    /**
     * Set customer ID with validation.
     * Customer ID must not be null or blank.
     * 
     * @param customerId The customer identifier
     * @throws IllegalArgumentException if ID is null or empty
     */
    public void setCustomerId(String customerId) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer ID cannot be empty."
            );
        }

        this.customerId = customerId.trim();
    }

    /**
     * Set customer full name with validation.
     * Name must be 2-60 characters containing only letters, accents, spaces, hyphens, or apostrophes.
     * 
     * @param fullName The customer's full name
     * @throws IllegalArgumentException if name format is invalid
     */
    public void setFullName(String fullName) {

        if (fullName == null ||
                !fullName.trim().matches(
                        "[A-Za-zÀ-ÿ' -]{2,60}"
                )) {

            throw new IllegalArgumentException(
                    "Enter a valid full name (2-60 characters, letters only)."
            );
        }

        this.fullName = fullName.trim();
    }

    /**
     * Set customer phone number with validation.
     * Phone number must be exactly 10 digits (South African format).
     * 
     * @param phoneNumber The customer's phone number
     * @throws IllegalArgumentException if phone number is not 10 digits
     */
    public void setPhoneNumber(String phoneNumber) {

        if (phoneNumber == null ||
                !phoneNumber.matches("\\d{10}")) {

            throw new IllegalArgumentException(
                    "Phone number must contain exactly 10 digits."
            );
        }

        this.phoneNumber = phoneNumber;
    }
    
    /**
     * Set customer's bank account with validation.
     * Customer must have an associated account.
     * 
     * @param account The customer's bank account
     * @throws IllegalArgumentException if account is null
     */
    public void setAccount(Account account) {

        if (account == null) {
            throw new IllegalArgumentException(
                    "Customer must have an account."
            );
        }

        this.account = account;
    }

    /**
     * FIXED: Override toString for better debugging and logging
     */
    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", accountType='" + account.getAccountType() + '\'' +
                '}';
    }
}

# ATM Banking System - Complete UML Diagrams

## 1. USE CASE DIAGRAM

```
                                    ┌─────────────────────────────┐
                                    │     ATM Banking System      │
                                    └─────────────────────────────┘
                                              △
                                              │
                    ┌─────────────────────────┼─────────────────────────┐
                    │                         │                         │
                    │                         │                         │
              ┌─────▼─────┐            ┌─────▼─────┐            ┌─────▼──────┐
              │   Login    │            │  Withdraw │            │   Deposit  │
              │   Account  │            │   Money   │            │   Money    │
              └─────▲─────┘            └─────▲─────┘            └─────▲──────┘
                    │                         │                         │
                    │                         │                         │
              ┌─────┴──────────────────────────┴─────────────────────────┘
              │
              │                    ┌────────────────────┐
              │                    │  Bank Customer     │
              │                    │  (User/Actor)      │
              │                    └────────────────────┘
              │                              △
              │                              │
              └──────────────────────────────┴──���──────┐
                                                       │
                                                       │
                    ┌──────────────────────────────────▼───────────┐
                    │                                              │
              ┌─────▼──────┐                                  ┌─────▼──────┐
              │  View Balance│                                │ Check      │
              │  and Account │                                │ Transaction│
              │   Details    │                                │  History   │
              └─────▲──────┘                                  └─────▲──────┘
                    │                                              │
                    │         ┌──────────────────┐                 │
                    └─────────┤   Logout Account  ├─────────────────┘
                              └──────────────────┘

┌─────────────────────────────────────────────────────────────────────────────┐
│                          USE CASE DESCRIPTIONS                              │
├─────────────────────────────────────────────────────────────────────────────┤
│ 1. LOGIN ACCOUNT                                                            │
│    - Actor enters account number and 4-digit PIN                           │
│    - System authenticates credentials                                      │
│    - System prevents access after 3 failed attempts (15 min lockout)      │
│    - Precondition: Customer has valid account                             │
│    - Postcondition: Customer is logged in and sees dashboard              │
│                                                                             │
│ 2. DEPOSIT MONEY                                                            │
│    - Actor enters deposit amount                                           │
│    - System validates amount (> R0.00, < R1,000,000)                      │
│    - System adds funds to account (no fees)                                │
│    - System records transaction in history                                │
│    - Precondition: Customer is logged in                                  │
│    - Postcondition: Account balance increased, receipt shown              │
│                                                                             │
│ 3. WITHDRAW MONEY                                                           │
│    - Actor enters withdrawal amount                                        │
│    - System validates amount (> R0.00, < R1,000,000)                      │
│    - System checks sufficient balance + fees                              │
│    - For Savings: enforces minimum balance (R100)                         │
│    - For Current: deducts R5.00 withdrawal fee                            │
│    - System dispenses cash and records transaction                        │
│    - Precondition: Customer is logged in, has sufficient funds            │
│    - Postcondition: Account balance decreased, receipt shown              │
│                                                                             │
│ 4. VIEW BALANCE AND ACCOUNT DETAILS                                        │
│    - Actor views account information                                       │
│    - System displays: Account number, type, balance, customer name        │
│    - Precondition: Customer is logged in                                  │
│    - Postcondition: Information displayed on dashboard                    │
│                                                                             │
│ 5. CHECK TRANSACTION HISTORY                                               │
│    - Actor views past transactions                                         │
│    - System displays all deposits/withdrawals with timestamps             │
│    - System shows balance after each transaction                          │
│    - Precondition: Customer is logged in                                  │
│    - Postcondition: Transaction list displayed in right panel             │
│                                                                             │
│ 6. LOGOUT ACCOUNT                                                           │
│    - Actor requests logout                                                 │
│    - System clears session and returns to login screen                    │
│    - Precondition: Customer is logged in                                  │
│    - Postcondition: Session terminated, login screen shown                │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 2. UML CLASS DIAGRAM (DETAILED)

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                        ATM BANKING SYSTEM CLASS DIAGRAM                      │
└──────────────────────────────────────────────────────────────────────────────┘

                              ┌──────────────────────┐
                              │  <<interface>>       │
                              │  Transactable        │
                              ├──────────────────────┤
                              │ + deposit()          │
                              │ + withdraw()         │
                              └──────────┬───────────┘
                                         △ implements
                                         │
                    ┌────────────────────┴────────────────────┐
                    │                                         │
    ┌───────────────────────────────────┐    ┌───────────────────────────────┐
    │    <<abstract>>                   │    │   CurrentAccount              │
    │    Account                        │    ├───────────────────────────────┤
    ├───────────────────────────────────┤    │ - WITHDRAWAL_FEE: 5.00        │
    │ - accountNumber: String           │    ├───────────────────────────────┤
    │ - pin: String                     │◄───┤ + CurrentAccount()            │
    │ - balance: double                 │    │ + calculateTransactionFee()   │
    │ - transactions: ArrayList         │    │ + getAccountType(): String    │
    ├───────────────────────────────────┤    └───────────────────────────────┘
    │ + Account()                       │
    │ + getAccountNumber(): String      │
    │ + setAccountNumber(String)        │
    │ + getPin(): String                │
    │ + setPin(String)                  │
    │ + getBalance(): double            │
    │ + setBalance(double)              │
    │ + getTransactions(): ArrayList    │
    │ + addTransaction(Transaction)     │
    │ + deposit(double)                 │
    │ + withdraw(double): boolean       │
    │ # calculateTransactionFee(): double
    │ # getAccountType(): String        │
    └───────────────────────────────────┘
                    △
                    │ extends
                    │
    ┌───────────────────────────────────┐
    │   SavingsAccount                  │
    ├───────────────────────────────────┤
    │ - MINIMUM_BALANCE: 100.00         │
    ├───────────────────────────────────┤
    │ + SavingsAccount()                │
    │ + calculateTransactionFee()       │
    │ + withdraw(double): boolean       │
    │ + getAccountType(): String        │
    └───────────────────────────────────┘


┌──────────────────────────────┐      ┌────────────────────────────────┐
│   Customer                   │      │   Transaction                  │
├──────────────────────────────┤      ├────────────────────────────────┤
│ - customerId: String         │      │ - type: String                 │
│ - fullName: String           │◄─────│ - amount: double               │
│ - phoneNumber: String        │ 1..* │ - balanceAfter: double         │
│ - account: Account           │      │ - dateTime: LocalDateTime      │
├──────────────────────────────┤      ├────────────────────────────────┤
│ + Customer()                 │      │ + Transaction()                │
│ + getCustomerId(): String    │      │ + getType(): String            │
│ + getFullName(): String      │      │ + getAmount(): double          │
│ + getPhoneNumber(): String   │      │ + getBalanceAfter(): double    │
│ + getAccount(): Account      │      │ + getDateTime(): LocalDateTime │
│ + setCustomerId(String)      │      │ + toString(): String           │
│ + setFullName(String)        │      └────────────────────────────────┘
│ + setPhoneNumber(String)     │
│ + setAccount(Account)        │
│ + toString(): String         │
└──────────────────────────────┘
           △
           │ has 1
           │
┌──────────────────────────────────────────────────────────┐
│   BankingSystem                                          │
├──────────────────────────────────────────────────────────┤
│ - customers: ArrayList<Customer>                        │
│ - failedLoginAttempts: Map<String, Integer>            │
│ - loginLockoutTime: Map<String, Long>                  │
│ - MAX_LOGIN_ATTEMPTS: 3                                 │
│ - LOCKOUT_DURATION_MINUTES: 15                         │
├──────────────────────────────────────────────────────────┤
│ + BankingSystem()                                        │
│ + login(): Customer                                      │
│ + deposit(): boolean                                     │
│ + withdraw(): boolean                                    │
│ + getBalance(): double                                   │
│ + getTransactionHistory(): ArrayList<Transaction>       │
│ + getAccountType(): String                              │
│ + getCustomerCount(): int                               │
│ + getRemainingLoginAttempts(): int                      │
│ + getLockoutTimeRemaining(): long                       │
│ - createSampleCustomers()                               │
│ - isAccountLocked(): boolean                            │
│ - recordFailedLoginAttempt(String)                      │
│ - logSecurityEvent(String, String)                      │
└──────────────────────────────────────────────────────────┘
           △
           │ uses
           │
┌──────────────────────────────────────────────────────────────────┐
│   ATMFrame extends JFrame                                        │
├──────────────────────────────────────────────────────────────────┤
│ - bankingSystem: BankingSystem                                   │
│ - loggedInCustomer: Customer                                     │
│ - cardLayout: CardLayout                                         │
│ - mainPanel: JPanel                                              │
│ - accountNumberField: JTextField                                 │
│ - pinField: JPasswordField                                       │
│ - balanceLabel: JLabel                                           │
│ - amountField: JTextField                                        │
│ - transactionArea: JTextArea                                     │
│ - statusLabel: JLabel                                            │
│ - [Multiple color constants for UI theme]                       │
├──────────────────────────────────────────────────────────────────┤
│ + ATMFrame()                                                      │
│ + main(String[]): void                                           │
│ - createLoginScreen(): void                                      │
│ - createDashboard(): void                                        │
│ - login(ActionEvent): void                                       │
│ - logout(): void                                                 │
│ - deposit(ActionEvent): void                                     │
│ - withdraw(ActionEvent): void                                    │
│ - getAmount(): Double                                            │
│ - updateBalance(): void                                          │
│ - updateHistory(): void                                          │
│ - loadDashboard(): void                                          │
│ - createButton(String, Color): JButton                          │
│ - showError(String): void                                        │
└──────────────────────────────────────────────────────────────────┘
```

---

## 3. ACTIVITY DIAGRAM - CENTRAL WORKFLOW

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                    ATM BANKING SYSTEM - MAIN WORKFLOW                        │
└──────────────────────────────────────────────────────────────────────────────┘

                                    ◇
                                    │
                                    ▼
                          ┌─────────────────┐
                          │   ATM Started   │
                          │   Login Screen  │
                          │     Displayed   │
                          └─────────────────┘
                                    │
                                    ▼
                          ┌─────────────────┐
                          │  User Enters    │
                          │ Account Number  │
                          │  & PIN          │
                          └─────────────────┘
                                    │
                                    ▼
                       ┌────────────────────────┐
                       │  Validate Input Format │
                       └────────────────────────┘
                                    │
                      ┌─────────────┴─────────────┐
                      │                           │
                      ▼                           ▼
                  ◇ Invalid              ◇ Valid Format
                  │                      │
    ┌─────────────▼──────────┐           ▼
    │  Display Error Message  │   ┌─────────────────┐
    │  (Format Invalid)       │   │ Account Locked? │
    │  Return to Login        │   └─────────────────┘
    └────────────────────────┘            │
                                  ┌───────┴────────┐
                                  │                │
                            ◇ Yes │          ◇ No  │
                            │     │          │     │
        ┌─────────────────────┐   │          │     ▼
        │  Display Lockout    │   │          │  ┌─────────────────┐
        │  Message + Time     │   │          │  │ Verify Account  │
        │  Return to Login    │   │          │  │ & PIN           │
        └────────────────────┘    │          │  └─────────────────┘
                                  │          │         │
                                  │          │         ▼
                                  │          │    ◇ Match?
                                  │          │    │
                                  │  ┌───────┴────┴───────┐
                                  │  │                   │
                                  │  ▼                   ▼
                                  │ ◇ Yes            ◇ No
                                  │ │                │
                    ┌─────────────┐││                │
                    │Clear Failed ││                ▼
                    │ Attempts    ││         ┌──────────────────┐
                    │Load Dashboard││        │ Increment Failed │
                    └─────────────┘│        │ Attempts         │
                                  │        └──────────────────┘
                                  │              │
                                  │              ▼
                                  │         ┌──────────────┐
                                  │         │ Attempts > 3?│
                                  │         └──────────────┘
                                  │              │
                                  │      ┌───────┴────────┐
                                  │      │                │
                                  │      ▼                ▼
                                  │    ◇ Yes           ◇ No
                                  │    │               │
                                  │    ▼               ▼
                                  │ ┌──────────┐  ┌──────────────┐
                                  │ │Lock      │  │Show Attempts │
                                  │ │Account   │  │Left & Return │
                                  │ │15 min    │  │to Login      │
                                  │ │Return    │  └──────────────┘
                                  │ │to Login  │
                                  │ └──────────┘
                                  │
                                  ▼
                          ┌──────────────────────┐
                          │   DASHBOARD SCREEN   │
                          │    DISPLAYED         │
                          │ (Account Info,       │
                          │  Balance, History)   │
                          └──────────────────────┘
                                    │
                                    ▼
                      ┌─────────────────────────┐
                      │  User Selects Action    │
                      └─────────────────────────┘
                                    │
            ┌───────────┬───────────┬───────────┐
            │           │           │           │
            ▼           ▼           ▼           ▼
        ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌──────────┐
        │ Deposit │ │Withdraw │ │ Logout  │ │ Clear    │
        │         │ │         │ │         │ │ Amount   │
        └────┬────┘ └────┬────┘ └────┬────┘ └──────────┘
             │           │           │
             │           │           │
             ▼           ▼           │
        ┌─────────────────────────┐  │
        │ User Enters Amount      │  │
        │ Selects Deposit/Withdraw│  │
        └─────────────────────────┘  │
             │                       │
             ▼                       │
        ┌──────────────────────┐    │
        │ Validate Amount      │    │
        │ - > R0.00            │    │
        │ - < R1,000,000       │    │
        │ - Valid Number       │    │
        └──────────────────────┘    │
             │                       │
    ┌────────┴────────┐             │
    │                 │             │
    ▼                 ▼             │
 ◇ Invalid       ◇ Valid           │
 │               │                 │
 │  ┌──────────┐ │                 │
 │  │Show Error│ │                 │
 │  │Message   │ │                 │
 │  │Return    │ │                 │
 │  │to Input  │ │                 │
 │  └──────────┘ │                 │
 │               ▼                 │
 │        ┌─────────────────┐      │
 │        │ Is Deposit?     │      │
 │        └─────────────────┘      │
 │               │                 │
 │      ┌────────┴────────┐        │
 │      │                 │        │
 │      ▼                 ▼        │
 │     ◇ Yes            ◇ No       │
 │     │                │          │
 │     │  ┌─────────────┐          │
 │     │  │ Check       │          │
 │     │  │ Sufficient  │          │
 │     │  │ Balance?    │          │
 │     │  └─────────────┘          │
 │     │  (amount + fees)          │
 │     │         │                 │
 │     │   ┌─────┴─────┐           │
 │     │   │           │           │
 │     │   ▼           ▼           │
 │     │  ◇ No       ◇ Yes         │
 │     │  │           │            │
 │     │  │    ┌──────────┐        │
 │     │  │    │Check Min │        │
 │     │  │    │Balance?  │        │
 │     │  │    │(Savings) │        │
 │     │  │    └──────────┘        │
 │     │  │         │              │
 │     │  │   ┌─────┴─────┐        │
 │     │  │   │           │        │
 │     │  │   ▼           ▼        │
 │     │  │  ◇ No       ◇ Yes      │
 │     │  │  │           │         │
 │     │  │  │           ▼         │
 │     │  │  │    ┌────────────┐   │
 │     │  │  │    │Process     │   │
 │     │  │  │    │Transaction │   │
 │     │  │  │    │Deduct Fees │   │
 │     │  │  │    │Update      │   │
 │     │  │  │    │Balance     │   │
 │     │  │  │    └────────────┘   │
 │     │  │  │         │           │
 │     │  │  │         ▼           │
 │     │  │  │    ┌────────────┐   │
 │     │  │  │    │Add to      │   │
 │     │  │  │    │Transaction│   │
 │     │  │  │    │History     │   │
 │     │  │  │    └────────────┘   │
 │     │  │  │         │           │
 │     │  │  └─────────┴─────────┐ │
 │     │  │                     │ │
 │     │  └────────────────┬────┘ │
 │     │                  │       │
 │     └──────────────────┴───────┘
 │                     │
 │                     ▼
 │        ┌────────────────────────┐
 │        │ Show Success Message   │
 │        │ Display Receipt        │
 │        │ Update Balance Display │
 │        │ Update History Display │
 │        └────────────────────────┘
 │                     │
 └─────────────────────┴────────────────┐
                       │                 │
                       │   ┌─────────────┘
                       │   │
                       ▼   ▼
                ┌──────────────────────┐
                │ Return to Dashboard  │
                │ Ready for Next Action│
                └──────────────────────┘
                         │
                         ▼
                    ◇ Continue?
                    │
         ┌──────────┴──────────┐
         │                     │
         ▼                     ▼
      ◇ Yes                 ◇ No
      │                     │
      │ (Return to         ▼
      │  Dashboard)    ┌─────────────────┐
      │               │ Confirm Logout  │
      │               └─────────────────┘
      │                     │
      │              ┌──────┴──────┐
      │              │             │
      │              ▼             ▼
      │            ◇ Yes        ◇ No
      │            │             │
      │  ┌─────────▼──────┐      │
      │  │Clear Session   │      │
      │  │Logout Customer │      │
      │  │Clear Fields    │      │
      │  │Return to Login │      │
      │  └────────────────┘      │
      │                          │
      │  ┌───────────────────────┘
      │  │
      │  ▼
      └──────────────────────────┐
                                 │
                                 ▼
                         ┌───────────────┐
                         │ Login Screen  │
                         │ Ready for Next│
                         │ Customer      │
                         └───────────────┘
                                 │
                                 ▼
                                 ◇
```

---

## 4. SEQUENCE DIAGRAM - LOGIN PROCESS

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                      ATM LOGIN SEQUENCE DIAGRAM                              │
└──────────────────────────────────────────────────────────────────────────────┘

Customer        ATMFrame          BankingSystem         Account            UI
   │                │                    │                │                │
   │  1: Enter       │                    │                │                │
   │  Account & PIN  │                    │                │                │
   ├───────────────►│                    │                │                │
   │                │                    │                │                │
   │                │  2: login()         │                │                │
   │                ├───────────────────►│                │                │
   │                │                    │                │                │
   │                │  3: Validate Input  │                │                │
   │                │◄────────────────────┤                │                │
   │                │                    │                │                │
   │                │  4: Check if Locked │                │                │
   │                ├───────────────────►│                │                │
   │                │                    │                │                │
   │                │  5: Search Customers│                │                │
   │                ├───────────────────►│                │                │
   │                │                    │                │                │
   │                │                    │  6: getAccountNumber()           │
   │                │                    ├───────────────►│                │
   │                │                    │                │                │
   │                │                    │◄───────────────┤                │
   │                │                    │  7: getPin()   │                │
   │                │                    ├───────────────►│                │
   │                │                    │                │                │
   │                │  8: Login Successful│                │                │
   │                │◄────────────────────┤                │                │
   │                │                    │                │                │
   │                │  9: Clear Failed    │                │                │
   │                │     Attempts        │                │                │
   │                ├───────────────────►│                │                │
   │                │                    │                │                │
   │                │  10: loadDashboard()                                  │
   │                ├────────────────────────────────────────────────────┐  │
   │                │  11: Update UI with                               │  │
   │                │      Account Info & Balance                       │  │
   │                │◄────────────────────────────────────────────────────┘  │
   │                │                    │                │                │
   │◄───────────────┤                    │                │                │
   │ Login Complete │                    │                │                │
   │ Dashboard      │                    │                │                │
   │ Displayed      │                    │                │                │
   │                │                    │                │                │

```

---

## 5. SEQUENCE DIAGRAM - WITHDRAWAL PROCESS

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                    ATM WITHDRAWAL SEQUENCE DIAGRAM                           │
└──────────────────────────────────────────────────────────────────────────────┘

Customer        ATMFrame          BankingSystem         Account         Transaction
   │                │                    │                │                  │
   │  1: Enter       │                    │                │                  │
   │  Withdrawal     │                    │                │                  │
   │  Amount         │                    │                │                  │
   ├───────────────►│                    │                │                  │
   │                │                    │                │                  │
   │                │  2: Validate Amount │                │                  │
   │                │  (>0, <1M, format) │                │                  │
   │                │                    │                │                  │
   │                │  3: withdraw()      │                │                  │
   │                ├───────────────────►│                │                  │
   │                │                    │                │                  │
   │                │                    │  4: withdraw()  │                  │
   │                │                    ├───────────────►│                  │
   │                │                    │                │                  │
   │                │                    │  5: getBalance()                   │
   │                │                    │◄───────────────┤                  │
   │                │                    │                │                  │
   │                │                    │  6: Sufficient? │                  │
   │                │                    │     (Check Fee) │                  │
   │                │                    │                │                  │
   │                │                    │  7: Calculate  │                  │
   │                │                    │     Fee (R5.00)│                  │
   │                │                    ├───────────────►│                  │
   │                │                    │                │                  │
   │                │                    │  8: Check Min   │                  │
   │                │                    │     Balance     │                  │
   │                │                    │     (Savings)   │                  │
   │                │                    │                │                  │
   │                │                    │  9: setBalance()                   │
   │                │                    ├───────────────►│                  │
   │                │                    │                │                  │
   │                │                    │  10: addTransaction()              │
   │                │                    ├───────────────────────────────────►│
   │                │                    │                │                  │
   │                │                    │  11: Record TX  │                  │
   │                │                    │     (type, amt) │                  │
   │                │                    │                │◄─────────────────┤
   │                │                    │                │                  │
   │                │  12: Success        │                │                  │
   │                │◄────────────────────┤                │                  │
   │                │                    │                │                  │
   │                │  13: updateBalance()                                    │
   │                ├────────────────────────────────────────────────────┐   │
   │                │  14: Show Success   │                │                  │
   │                │      Message        │                │                  │
   │                │  15: Dispense Cash  │                │                  │
   │                │  16: Update UI      │                │                  │
   │                │◄────────────────────────────────────────────────────┘   │
   │                │                    │                │                  │
   │◄───────────────┤                    │                │                  │
   │ Cash & Receipt │                    │                │                  │
   │ Displayed      │                    │                │                  │
   │                │                    │                │                  │

```

---

## 6. STATE DIAGRAM - CUSTOMER SESSION STATES

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                    CUSTOMER SESSION STATE DIAGRAM                            │
└──────────────────────────────────────────────────────────────────────────────┘


                    ┌─────────────────────┐
                    │   Initial State     │
                    │   (ATM Powered On)  │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │  LOGIN_SCREEN       │
                    │  (Waiting for Input)│
                    └──────────┬──────────┘
                               │
        ┌──────────────────────┼──────────────────────┐
        │                      │                      │
        │ enter credentials    │                      │
        ▼                      ▼                      ▼
    ◇ Valid              ◇ Invalid            ◇ Account Locked
    │                    │                    │
    │                    ▼                    ▼
    │             ┌──────────────┐    ┌──────────────────┐
    │             │Show Error    │    │ACCOUNT_LOCKED    │
    │             │Failed Attempt│    │(15 min Lockout)  │
    │             │Count Message │    └────────┬─────────┘
    │             └──────┬───────┘             │
    │                    │                     │
    │                    │  return to login    │
    │                    ▼                     │
    │             ┌──────────────┐             │
    │             │LOGIN_SCREEN  │             │
    │             └──────────────┘             │
    │                                          │
    │             ┌──────────────────────────┐ │
    │             │ Lockout expires after    │ │
    │             │ 15 minutes               │ │
    │             └──────────────┬───────────┘ │
    │                            │             │
    │                            ▼             │
    │                       LOGIN_SCREEN       │
    │                       (Retry Allowed)    │
    │                                          │
    │ (All Failed Attempts Cleared)            │
    │                                          │
    ▼                                          │
┌────────────────────┐                         │
│ LOGGED_IN          │                         │
│ (Dashboard Active) │                         │
└────────┬───────────┘                         │
         │                                     │
         ├─────────────────┬──────────────────┐│
         │                 │                  ││
         │                 │                  │└─────────────┐
         │                 │                  │              │
    ┌────▼──┐         ┌────▼────┐       ┌────▼────┐    ┌────▼──────┐
    │Deposit│         │Withdraw │       │View     │    │Logout     │
    │Money  │         │Money    │       │Details  │    │Session    │
    └────┬──┘         └────┬────┘       └────┬────┘    └────┬──────┘
         │                 │                  │             │
         │  Process TX     │  Process TX      │             │
         │  Update Balance │  Update Balance  │             │
         │                 │  Apply Fees      │             │
         │                 │                  │             │
         └─────────────────┼──────────────────┘             │
                           │                                │
                   ┌───────▼────────┐                       │
                   │ Transaction    │                       │
                   │ Recorded       │                       │
                   │ History Updated│                       │
                   └───────┬────────┘                       │
                           │                                │
                           ▼                                │
                  ┌────────────────┐                        │
                  │ LOGGED_IN      │                        │
                  │ Ready for      │                        │
                  │ Next Action    │                        │
                  └────────┬───────┘                        │
                           │                                │
                           └────────────────────────────────┘
                                    │
                                    ▼
                           ┌────────────────┐
                           │ LOGIN_SCREEN   │
                           │ (Session Reset)│
                           │ Customer Logged│
                           │ Out            │
                           └────────┬───────┘
                                    │
                                    ▼
                           ┌────────────────┐
                           │  ATM Ready for │
                           │  Next Customer │
                           └────────────────┘


STATE DESCRIPTIONS:
───────────────────────────────────────────────────────────────────────────────
LOGIN_SCREEN      - Initial state, waiting for customer input
                  - Customer enters account number and PIN
                  - System validates credentials
                  
LOGGED_IN         - Customer successfully authenticated
                  - Dashboard displayed with account info
                  - Ready to perform transactions
                  
ACCOUNT_LOCKED    - Too many failed login attempts (3)
                  - Account locked for 15 minutes
                  - Cannot attempt login during lockout period
                  
LOGOUT_CONFIRM    - Customer confirms logout
                  - Session cleared
                  - Return to login screen
```

---

## KEY DESIGN OBSERVATIONS

### Strengths:
1. ✅ Clear separation of concerns (MVC pattern)
2. ✅ Proper abstraction with Account hierarchy
3. ✅ Input validation at multiple levels
4. ✅ Transaction history tracking
5. ✅ Professional UI with BlueWave theme

### Improvements Made:
1. ✅ Removed fees from deposits
2. ✅ Added brute-force protection (3 attempts, 15 min lockout)
3. ✅ Added security logging
4. ✅ Enhanced PIN security with char array clearing
5. ✅ Better error handling and validation

### Recommended Future Enhancements:
1. 📌 Database persistence (currently in-memory only)
2. 📌 Session timeout after inactivity
3. 📌 Transaction limits per day
4. 📌 Customer registration system
5. 📌 SMS/Email transaction notifications
6. 📌 Card reader integration
7. 📌 Currency denomination selection for withdrawals
8. 📌 Biometric authentication support


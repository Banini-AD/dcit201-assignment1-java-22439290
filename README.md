# DCIT 201 Assignment 1

Name: Banini Augustine Mawuli Davordzie.

Student ID: 22439290

Repository Link: [Code on Github](https://github.com/Banini-AD/dcit201-assignment1-java-22439290)

## How to Run

1. **Clone or download the projects repository and navigate to the specific questions directory:**

    ```bash
    cd dcit201-assignment1-java-22439290/question-directory
    ```

2. **Compile the Java files:**

   ```bash
   javac MainClasses.java Test.java
   ```

   (Note: Replace `MainClass.java` and `Test.java` with the actual class file name(s) and the testing file name respectively);

3. **Run the test Program:**

   ```bash
   java Test.java
   ```

   (Note: Replace `Test.java` with the actual test file name);

## Output of each question

### Question 1 (Encapsulation)

```text
Valid deposit: true
Invalid deposit: false
Withdraw with wrong PIN: false
Successful withdrawal: true
Transfer to Akua: true
Withdraw larger than balance: false
Withdraw breaking daily limit: false
Change PIN: true
Fredrick 024****300 : GHS 96300.00
Akua 024****020 : GHS 2500.00
Exception in thread "main" java.lang.IllegalArgumentException: Phone number must be 10 digits starting with 0.
        at MoMoWallet.<init>(MoMoWallet.java:19)
        at WalletTest.main(WalletTest.java:37)
```

### Question 2 (Inheritance)

```text
Reg: GR-1234-24 | Capacity: 15 | Accra - Nsawam
Fare (GHS): 18.50


Reg: GW-0337-20 | Capacity: 4 | A/C: true
Fare (GHS): 40.20


Reg: GN-3848-26 | Capacity: 35 | Company: Voltic
Fare (GHS): 36.00


Reg: NW-1212-25 | Capacity: 41 | Company: H & H | Wi-Fi: true
Fare (GHS): 52.50

```

### Question 3 (Polymorphism)

```text
Staff Id: EMP1 | Staff Name: Ama | Staff Role: Salaried | Staff Pay: 3500.00
Staff Id: EMP2 | Staff Name: Eddy | Staff Role: Hourly | Staff Pay: 3650.00
Staff Id: EMP3 | Staff Name: Elvis | Staff Role: Commission | Staff Pay: 3000.00
Staff Id: INT1 | Staff Name: Kojo | Staff Role: Intern | Staff Pay: 1200.00

Total Payroll: GHS 11350.00

BONUS CHECK (Ama)
Bonus (10%): GHS 350.00
Bonus (20%):  GHS 700.00


Ama is on a fixed amount.
Eddy worked 175.0 hours.
Elvis sold GHS 15000.00.
Kojo is on a fixed amount.
```

## Answers to each question

### Question 1: Encapsulation

`setBalance` is not included to ensure that a wallet's balance is only change through controlled actions like withdrawal, deposits and transfers. Including `setBalance` could make people set balance to invalid values like 0 or negative values.

`getPin` is not included to ensure that user's bank rmations are secure. Including `getPin` may cause unauthorized people to gain access to their banking informations

### Question 2: Inheritance

#### Class Hierarchy

```text
         Vehicle
         /   |   \
        /    |    \
   Trotro   Taxi   IntercityBus
                     \
                     VipBus
```

#### Compiler Error

```text
.\Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  public String getRegistrationNumber() {
                ^
  overridden method is final
1 error
```

The method is marked with `final` in the vehicle class, marking a method as `final` prevents any subclass from overriding or modifying its implementation.

### Question 3: Polymorphism

Compile-Time Polymorphism is shown in Payroll.java, the two overloaded versions of calculateBonus.

Runtime Polymorpism is shown in the subclasses (`HourlyEmployee`, `CommissionEmployee`, and `Intern`), overriding `calculatePay()` and `getRole()` from `Employee`. It's also shown in `Payroll.totalPayroll(Employee[] staff)`, when calling `emp.calculatePay()` inside the loop and in `Employee.toString()`, when calling `getRole()` and `calculatePay()` while printing each element of the `Employee[]` array in `PayrollTest.java`.

Even though the array is declared as `Employee[]` staff, each slot in the array stores a reference pointing to a specific subclass object in memory (`HourlyEmployee`, `CommissionEmployee`, or `Intern`).

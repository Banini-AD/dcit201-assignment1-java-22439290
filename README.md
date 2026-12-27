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

```bash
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

## Answers to each question

### Question 1: Encapsulation

`setBalance` is not included to ensure that a wallet's balance is only change through controlled actions like withdrawal, deposits and transfers. Including `setBalance` could make people set balance to invalid values like 0 or negative values.

`getPin` is not included to ensure that user's bank rmations are secure. Including `getPin` may cause unauthorized people to gain access to their banking informations

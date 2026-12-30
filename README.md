# Food delivery system

A Java Swing app for a catering company, with separate windows for administrators, employees and clients. University project for the Fundamental Programming Techniques course, 2022.

- Administrators add, edit and delete menu items, combine items into a menu, and generate reports.
- Clients filter the menu by name, price, rating and nutrition values, and place orders. Each order produces a bill in a text file.
- The employee window lists incoming orders.

## How it works

- `BaseProduct` and `CompositeProduct` follow the Composite pattern, so a combined menu calculates its own price and nutrition values.
- Filters and reports use Java streams.
- The starting menu comes from `products.csv`. The app saves its state with Java serialization.

## Run it

The windows are IntelliJ `.form` files, and IntelliJ compiles them into the classes. Run the app from IntelliJ IDEA, not from the Maven command line.

1. Open the folder in IntelliJ IDEA with JDK 17.
2. Run `Main`.

There are no accounts on the first run. Register one in the login window and choose its role.

The full write-up is in [docs/documentation.pdf](docs/documentation.pdf).

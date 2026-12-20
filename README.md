# Inventory & Billing Engine (Java)

A console-based inventory management and billing system built in Java using `HashMap` for fast $O(1)$ product lookup, real-time stock management, and automated GST invoicing.

## Features
- View real-time product inventory with ID, price, and stock count
- Add items to cart with stock validation using `HashMap`
- Automated 10% discount threshold (on subtotals ≥ ₹2,000) and 18% GST calculation
- Itemized Tax Invoice generation

## Tech Stack
- Java (JDK 25), OOPs, Collections (`HashMap`, `Map.Entry`)

## How to Run
javac InventoryBillingApp.java
java InventoryBillingApp

## Output
![Program Output](output.png)

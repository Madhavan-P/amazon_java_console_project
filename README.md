"# amazon_java_console_project"

# Amazon Shopping Application - Java

This is a console-based shopping application that I built using Java as a practice project.

I wanted to use the Java concepts I was learning in a single project instead of solving only small individual programs. So I tried to build a simple shopping flow similar to an e-commerce application.

## What can I do in this application?

- Create a new user account
- Login using User ID and password
- Recover credentials using contact number and OTP
- Browse different product categories
- Select and customize products
- Select quantity
- Calculate the total price
- Confirm or cancel orders
- View previous orders
- Calculate GST
- Make a simulated payment using GPay or PhonePe
- Verify payment using OTP

## Product Categories

Currently, the application contains:

- Shirts
  - Formal Shirts
  - Casual Shirts
  - T-Shirts
  - Different sleeve, color and material options

- Pants
  - Formal Pants
  - Casual Pants
  - Jeans
  - Different sizes from Small to XXL

- Laptops
  - Dell
  - HP
  - Lenovo
  - Mac
  - RAM, storage, generation and processor options

- Smartphones
  - Samsung
  - Vivo
  - Redmi
  - Apple
  - RAM, storage and processor options

## Java Concepts Used

While building this project, I practiced:

- Variables and data types
- `Scanner` for user input
- `if-else`
- `switch`
- Loops
- Methods
- Method parameters and return values
- `static` variables and methods
- Boolean conditions
- String handling
- Type casting
- `Math.random()`
- `Thread.sleep()`

## How the application works

The basic flow is:

```text
Start
  ↓
Sign Up / Login
  ↓
Shopping Page
  ↓
Select Category
  ↓
Select Product
  ↓
Customize Product
  ↓
Select Quantity
  ↓
Confirm Order
  ↓
Calculate Total + GST
  ↓
Payment
  ↓
OTP Verification
  ↓
Order Placed
  ↓
View Orders
```

## What I learned

The main thing I learned from this project is that writing individual Java programs and building an application are two different experiences.

When building this project, I had to think about how one part of the program should connect with another part. For example, the selected products need to be stored, the price needs to be calculated, the order needs to be confirmed, and finally the order should appear in the order history.

I also got more comfortable with breaking a large problem into smaller methods and handling different conditions using loops and `switch`.

There is definitely a lot that can be improved in this project, but building it from scratch helped me understand Java much better.

## Future Improvements

Some things I would like to improve in the future:

- Use OOP properly with classes and objects
- Store users and orders using a database
- Improve password handling and security
- Add a proper cart system
- Add product search
- Add product removal from cart
- Add payment integration
- Build a GUI/web version of the application
- Improve input validation and error handling

## How to Run

1. Clone this repository.
2. Open the project in any Java IDE.
3. Compile the Java file.
4. Run the `Amazon` class.
5. Follow the instructions shown in the console.
# amazon_java_console_project

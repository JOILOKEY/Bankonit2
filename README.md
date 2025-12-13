# Bankonit2 

Create User class with username and PIN, and login functionality.

Create Customer class (extends User) with checking and savings accounts. Customers can view balances and calculate interest.

Create CheckingAccount and SavingsAccount classes; savings account can apply interest.

Create Admin class (extends User) with default username and PIN. Admin can view reports, add users, and apply interest.

Create Bank class to manage the admin, customer list, and main menu.

Main menu lets users log in as admin, customer, or exit.

Admin login shows admin menu; Bank handles admin actions on customer list.

Customer login checks username and PIN, then starts customer menu if successful.

Admin actions: show full report, add user, apply interest to savings.

Bank saves and loads customers using serialization to keep data across runs.

Use sample data for testing at startup.

Program starts by creating Bank instance, loading customers, and showing the main menu.

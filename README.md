# ZenPoint

A point-of-sale desktop app for small shops, built with Java Swing and MySQL. Cashiers bill customers and print receipts, product managers look after products, stock and suppliers, and managers get a live dashboard and sales reports.

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![JasperReports](https://img.shields.io/badge/JasperReports-1B5E9E)
![FlatLaf](https://img.shields.io/badge/FlatLaf-3E7CB1)
![JUnit](https://img.shields.io/badge/JUnit-25A162?logo=junit5&logoColor=white)
![NetBeans](https://img.shields.io/badge/Apache_NetBeans-1B6AC6?logo=apachenetbeanside&logoColor=white)

## Screenshots

![Dashboard](docs/dashboard.png)

![Billing](docs/billing.png)

![Stock](docs/stock.png)

![Reports](docs/reports.png)

The screenshots use made up sample data.

## What it does

- Billing: find a product by barcode, build the bill, take the payment, print the receipt, stock goes down automatically
- Products with categories and brands, stock with buy and sell price, suppliers
- Users with three roles, passwords stored as salted PBKDF2 hashes, new passwords need at least 8 characters with upper and lower case, a digit and a special character
- Dashboard: revenue and profit against last month, customers today against yesterday, low stock list, ten best sellers
- Reports for products, stock, users and sales (today or this month)
- Database backup and restore from the settings page

## Roles

| Role | Can open |
|---|---|
| Cashier | Billing |
| Product manager | Products, stock, billing, settings |
| Manager | Everything, including the dashboard, users and reports |

## Setup

You need JDK 17, MySQL 8 and Apache NetBeans. The backup and restore paths are Windows paths.

1. Import `database/zenpoint.sql`, then `database/starter-data.sql`. If you already have a database from an older version, run `database/security-migration.sql` on it instead.

2. Copy `mysql.cnf.example` to `mysql.cnf` in the project folder and enter your MySQL details. Copy `app.properties.example` to `app.properties` and set the paths to `mysql`, `mysqldump` and the backup folder.

3. Open the project in NetBeans and build it once.

4. Create the first user. Make a password hash:

   ```
   java -cp build/classes zenpoint.password.PasswordHash "your-password"
   ```

   Then run this with your email and the hash:

   ```sql
   INSERT INTO `user` (`u_name`, `email`, `password`, `mobile`, `status_status_id`, `role_role_id`)
   VALUES ('Owner', 'you@example.com', 'PASTE_HASH_HERE', '0770000000', 1, 2);
   ```

5. Run the project (main class `zenpoint.gui.Login`) and sign in.

## Tests

`ValidationTest` and `PasswordHashTest` in `test/`, run them from NetBeans.

## License

Free to use and modify for learning and personal projects. Not for commercial use or resale without written permission, see [LICENSE](LICENSE). The libraries in `lib/` keep their own licenses.

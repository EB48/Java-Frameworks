# Inventory Management System
## Project Overview
This Inventory Management System is a web application designed to help a shop manage its products and parts. The application allows users to add, update, and delete inventory items, monitor stock levels, and process product purchases while enforcing minimum and maximum inventory requirements.

# Features and Enhancements
## User Interface
- Customized the HTML user interface to display the shop name, product names, and part names.
- Added an **About** page to provide information about the company.
- Implemented navigation between the About page and the main inventory screen.

## Sample Inventory
- Added sample inventory data consisting of five parts and five products.
- Preserved existing database records by ensuring that sample data does not overwrite existing inventory.

## Product Purchasing
- Added a **Buy Now** button to the product list alongside the existing update and delete buttons.
- Implemented purchasing functionality that decreases the selected product's inventory by one.
- Ensured that purchasing a product does not change the inventory quantities of its associated parts.
- Added success and failure messages to inform users of the purchase outcome.

## Minimum and Maximum Inventory
-	Added minimum and maximum inventory fields to the Part entity.
-	Updated the sample inventory to include minimum and maximum stock levels.
-	Added input fields to the InhousePartForm and OutsourcedPartForm forms so users can set the inventory limits.
-	Updated the inventory validation logic to ensure that the inventory is between or at the minimum and maximum value.
-	Renamed the file used for persistent storage.

## Inventory Validation
-	Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts. 
-	Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum. 
-	Display error messages when adding and updating parts if the inventory is greater than the maximum.

## Unit Testing and Code Cleanup
-	Added two unit tests to the PartTest class in the test package to verify minimum and maximum inventory functionality.
-	Removed unused validator class files to improve code organization and maintainability.

package _26318.q10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try {
            System.out.print("Enter Entity ID (>0): ");
            int id = Integer.parseInt(s.nextLine());

            System.out.print("Enter Created Date: ");
            String createdDate = s.nextLine();

            System.out.print("Enter Updated Date: ");
            String updatedDate = s.nextLine();

            System.out.print("Enter Store Name: ");
            String storeName = s.nextLine();

            System.out.print("Enter Store Address: ");
            String storeAddress = s.nextLine();

            System.out.print("Enter Store Email: ");
            String storeEmail = s.nextLine();

            System.out.print("Enter Category Name: ");
            String categoryName = s.nextLine();

            System.out.print("Enter Category Code (>=3 chars): ");
            String categoryCode = s.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = s.nextLine();

            System.out.print("Enter Product Code: ");
            String productCode = s.nextLine();

            System.out.print("Enter Product Price (>0): ");
            double price = Double.parseDouble(s.nextLine());

            System.out.print("Enter Customer Name: ");
            String customerName = s.nextLine();

            System.out.print("Enter Customer Contact Number: ");
            String contactNumber = s.nextLine();

            System.out.print("Enter Customer Address: ");
            String customerAddress = s.nextLine();

            System.out.print("Enter Order Date: ");
            String orderDate = s.nextLine();

            System.out.print("Enter Order ID: ");
            String orderId = s.nextLine();

            System.out.print("Enter Payment Method: ");
            String paymentMethod = s.nextLine();

            System.out.print("Enter Payment Status: ");
            String paymentStatus = s.nextLine();

            System.out.print("Enter Shipping Address: ");
            String shippingAddress = s.nextLine();

            System.out.print("Enter Shipping Cost (>=0): ");
            double shippingCost = Double.parseDouble(s.nextLine());

            OrderRecord record = new OrderRecord(
                    id, createdDate, updatedDate,
                    storeName, storeAddress, storeEmail,
                    categoryName, categoryCode,
                    productName, productCode, price,
                    customerName, contactNumber, customerAddress,
                    orderDate, orderId,
                    paymentMethod, paymentStatus,
                    shippingAddress, shippingCost
            );

            record.calculateTotalAmount();

            System.out.println("\n--- Order Record 26318 ---");
            System.out.println("ID: " + record.getId());
            System.out.println("Created Date: " + record.getCreatedDate());
            System.out.println("Updated Date: " + record.getUpdatedDate());
            System.out.println("Store Name: " + record.getStoreName());
            System.out.println("Store Address: " + record.getAddress());
            System.out.println("Store Email: " + record.getEmail());
            System.out.println("Category Name: " + record.getCategoryName());
            System.out.println("Category Code: " + record.getCategoryCode());
            System.out.println("Product Name: " + record.getProductName());
            System.out.println("Product Code: " + record.getProductCode());
            System.out.println("Product Price: " + record.getPrice());
            System.out.println("Customer Name: " + record.getCustomerName());
            System.out.println("Customer Contact: " + record.getContactNumber());
            System.out.println("Customer Address: " + record.getCustomerAddress());
            System.out.println("Order Date: " + record.getOrderDate());
            System.out.println("Order ID: " + record.getOrderId());
            System.out.println("Payment Method: " + record.getPaymentMethod());
            System.out.println("Payment Status: " + record.getPaymentStatus());
            System.out.println("Shipping Address: " + record.getShippingAddress());
            System.out.println("Shipping Cost: " + record.getShippingCost());
            System.out.println("Total Amount: " + record.getTotalAmount() + " 26318");

        } catch (ShoppingException e) {
            System.out.println("Validation Error: " + e.getMessage() + " 26318");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. 26318");
        } finally {
            s.close();
        }
    }
}

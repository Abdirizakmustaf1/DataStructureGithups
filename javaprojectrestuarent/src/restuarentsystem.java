
import java.util.Scanner;

public class restuarentsystem {
    static class FoodOrder {

        private int idNumber;
        private String customerName;
        private String meal;
        private double cost;

        public FoodOrder(int idNumber, String customerName,
                         String meal, double cost) {
            this.idNumber = idNumber;
            this.customerName = customerName;
            this.meal = meal;
            this.cost = cost;
        }

        public int getIdNumber() {
            return idNumber;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getMeal() {
            return meal;
        }

        public double getCost() {
            return cost;
        }
    }
    static class RestaurantQueue {

        private FoodOrder[] orders;
        private int start;
        private int end;
        private int total;
        private int maxSize;

        public RestaurantQueue(int maxSize) {
            this.maxSize = maxSize;
            orders = new FoodOrder[maxSize];

            start = 0;
            end = -1;
            total = 0;
        }
        public void insertOrder(FoodOrder newOrder) {

            if (total == maxSize) {
                System.out.println("Sorry, the queue is full!");
                return;
            }

            end = (end + 1) % maxSize;
            orders[end] = newOrder;
            total++;

            System.out.println("new order registered!");
        }
        public void showOrders() {

            if (total == 0) {
                System.out.println("There are no orders yet.");
                return;
            }

            System.out.println("\n========== RESTAURANT ORDERS ==========");

            System.out.printf("%-12s %-15s %-15s %-10s%n",
                    "ID Number", "Customer", "Meal", "Cost");

            for (int i = 0; i < total; i++) {
                int position = (start + i) % maxSize;
                printOrder(orders[position]);
            }
        }

        public void showFirst() {

            if (total == 0) {
                System.out.println("The queue has no orders.");
                return;
            }

            System.out.println("\n earliest order:");
            printOrder(orders[start]);
        }
        public void showLast() {

            if (total == 0) {
                System.out.println("The queue has no orders.");
                return;
            }

            System.out.println("\nmost recent order:");
            printOrder(orders[end]);
        }
        public void showTotal() {
            System.out.println("\nnumber of waiting orders: " + total);
        }
        public void findOrder(int targetId) {

            boolean exists = false;

            for (int i = 0; i < total; i++) {

                int position = (start + i) % maxSize;

                if (orders[position].getIdNumber() == targetId) {

                    System.out.println("\nmatching order:");
                    printOrder(orders[position]);

                    exists = true;
                    break;
                }
            }

            if (!exists) {
                System.out.println("no matching order was found.");
            }
        }

        public void printOrder(FoodOrder item) {

            System.out.printf("%-12d %-15s %-15s $%-9.2f%n",
                    item.getIdNumber(),
                    item.getCustomerName(),
                    item.getMeal(),
                    item.getCost());
        }

        public void completeOrder() {

            if (total == 0) {
                System.out.println("There is no order to complete.");
                return;
            }

            System.out.println("\ncompleted order:");
            printOrder(orders[start]);

            orders[start] = null;

            start = (start + 1) % maxSize;
            total--;

            if (total == 0) {
                start = 0;
                end = -1;
            }
        }
    }
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        RestaurantQueue foodQueue = new RestaurantQueue(10);
        System.out.println("     FOOD ORDER SYSTEM");
        System.out.print("Enter number of orders: ");
        int orderCount = scanner.nextInt();

        if (orderCount < 0 || orderCount > 10) {
            System.out.println("Please enter a value from 0 to 10.");
            scanner.close();
            return;
        }
        for (int i = 0; i < orderCount; i++) {

            System.out.println("\nOrder Information " + (i + 1));

            System.out.print("ID Number: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Customer Name: ");
            String name = scanner.nextLine();

            System.out.print("Meal Name: ");
            String meal = scanner.nextLine();

            System.out.print("Meal Cost: ");
            double cost = scanner.nextDouble();

            FoodOrder customerOrder =
                    new FoodOrder(id, name, meal, cost);

            foodQueue.insertOrder(customerOrder);
        }
        foodQueue.showOrders();
        foodQueue.showFirst();
        foodQueue.showLast();
        foodQueue.showTotal();
        System.out.print("\nEnter ID number to find: ");
        int searchNumber = scanner.nextInt();
        foodQueue.findOrder(searchNumber);

        scanner.close();
    }
}

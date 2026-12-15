import java.util.LinkedList;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<String>();

        int choice;
        String stop;
        int position;

        do {
            System.out.println("\n--- BUS ROUTE MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove Bus Stop");
            System.out.println("5. Search Bus Stop");
            System.out.println("6. Display Route");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();
                    stops.addFirst(stop);
                    System.out.println("Bus stop added successfully");
                    break;

                case 2:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();
                    stops.addLast(stop);
                    System.out.println("Bus stop added successfully");
                    break;

                case 3:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();

                    System.out.print("Enter position: ");
                    position = sc.nextInt();

                    if (position >= 1 && position <= stops.size() + 1) {
                        stops.add(position - 1, stop);
                        System.out.println("Bus stop added successfully");
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop to remove: ");
                    stop = sc.nextLine();

                    if (stops.remove(stop)) {
                        System.out.println("Bus stop removed successfully");
                    } else {
                        System.out.println("Bus stop not found");
                    }
                    break;

                case 5:
                    System.out.print("Enter bus stop to search: ");
                    stop = sc.nextLine();

                    if (stops.contains(stop)) {
                        System.out.println("Bus stop found");
                    } else {
                        System.out.println("Bus stop not found");
                    }
                    break;

                case 6:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);

        sc.close();
    }
}

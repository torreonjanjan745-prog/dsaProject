package commerce;
     import java.util.Scanner;
    public class Commerce {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int choice = 0;
        while (choice != 4) {
            System.out.println("\nPLEASE CHOOSE A SELLER");
            System.out.println();
            System.out.println("1. JHAN JHAN G TORREON");
            System.out.println("2. ANNIEL VALLADOLID");
            System.out.println("3. SAJOL LEFREY DAWN");
            System.out.println("4. EXIT");
            System.out.println();

            System.out.print("Please choose your seller: ");

            try {

                choice = scanner.nextInt();

                switch (choice) {

                    case 1:

                        String product[] = {
                            "T-Shirt",
                            "1123455",
                            "JHAN JHAN G TORREON"
                        };

                        System.out.println("\nPRODUCT NAME: " + product[0]);
                        System.out.println("PRODUCT ID: " + product[1]);
                        System.out.println("SELLER: " + product[2]);
                        break;

                    case 2:

                        String product2[] = {
                            "Jeans",
                            "1123456",
                            "ANNIEL VALLADOLID"
                        };

                        System.out.println("\nPRODUCT NAME: " + product2[0]);
                        System.out.println("PRODUCT ID: " + product2[1]);
                        System.out.println("SELLER: " + product2[2]);
                        break;

                    case 3:

                        String product3[] = {
                            "Shoes",
                            "1123457",
                            "SAJOL LEFREY DAWN"
                        };

                        System.out.println("\nPRODUCT NAME: " + product3[0]);
                        System.out.println("PRODUCT ID: " + product3[1]);
                        System.out.println("SELLER: " + product3[2]);
                        break;

                    case 4:

                        System.out.println("\nTHANK YOU!");
                        break;

                    default:

                        System.out.println("\nINVALID CHOICE!");
                        break;
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println("\nPLEASE INPUT A NUMBER ONLY!");

                scanner.nextLine();
            }
        }

        scanner.close();
    }
}

import java.util.Scanner;
public class SoshaTile{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length in meters: ");
        double length = sc.nextDouble();

        System.out.println("Enter the width in meters: ");
        double width = sc.nextDouble();

        System.out.println("P/p -> Porcelain");
        System.out.println("C/c -> Ceramic");
        System.out.println("L/l -> Laminated");
        System.out.println("Enter the product tile: ");
        char productTile = sc.next().charAt(0);

        double area = length * width;
        double numberOfBox = 0;
        double amountDue = 0;
        String productName = "";

        switch (productTile) {
            case 'P':
            case 'p':
                numberOfBox = Math.ceil(area / 1.44);
                amountDue = numberOfBox * 179.99;
                productName = "Porcelain";
                break;

            case 'C':
            case 'c':
                numberOfBox = Math.ceil(area / 2.5);
                amountDue = numberOfBox * 119.99;
                productName = "Ceramic";
                break;

            case 'L':
            case 'l':
                numberOfBox = Math.floor(area / 2.1);
                amountDue = numberOfBox * 139.99;
                productName = "Laminated";
                break;

            default:
                System.out.println("Invalid product tile");
                sc.close();
                return;
        }

        System.out.println("========= SoshaTile =========");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Product tile: " + productName);
        System.out.println("Area: " + area);
        System.out.println("No. of boxes: " + numberOfBox);
        System.out.println("Amount Due: R " + amountDue);
        System.out.println("THANK YOU FOR YOUR SERVICE");
        System.out.println("========= SoshaTile =========");

        sc.close();
    }
}
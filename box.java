import java.util.Scanner;
class Sheet2D {
    double length, breadth;
    final int COST_PER_SQFT = 40;

    void read2D() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of sheet: ");
        length = sc.nextDouble();
        System.out.print("Enter breadth of sheet: ");
        breadth = sc.nextDouble();
    }

    double calculateCost2D() {
        double area = length * breadth;
        return area * COST_PER_SQFT;
    }
}
class Box3D extends Sheet2D {
    double height;
    final int COST_PER_CUBICFT = 60;

    void read3D() {
        read2D();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height of box: ");
        height = sc.nextDouble();
    }

    double calculateCost3D() {
        double volume = length * breadth * height;
        return volume * COST_PER_CUBICFT;
    }
}
class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. 2D Sheet");
        System.out.println("2. 3D Box");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            Sheet2D sheet = new Sheet2D();
            sheet.read2D();
            System.out.println("Cost of plastic sheet: Rs " + sheet.calculateCost2D());
        }
        else if (choice == 2) {
            Box3D box = new Box3D();
            box.read3D();
            System.out.println("Cost of plastic box: Rs " + box.calculateCost3D());
        }
        else {
            System.out.println("Invalid choice");
        }
    }
}

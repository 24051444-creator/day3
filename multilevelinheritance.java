import java.util.Scanner;
class Plate {
    double length, width;

    Plate() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        length = sc.nextDouble();
        System.out.print("Enter width: ");
        width = sc.nextDouble();

        System.out.println("Plate constructor executed");
    }

    void display() {
        System.out.println("Length: " + length);
        System.out.println("Width : " + width);
    }
}
class Box extends Plate {
    double height;

    Box() {
        super();   // calls Plate constructor
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height: ");
        height = sc.nextDouble();

        System.out.println("Box constructor executed");
    }

    void display() {
        super.display();
        System.out.println("Height: " + height);
    }
}
class WoodBox extends Box {
    double thick;

    WoodBox() {
        super();   // calls Box constructor
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter thickness: ");
        thick = sc.nextDouble();

        System.out.println("WoodBox constructor executed");
    }

    void display() {
        super.display();
        System.out.println("Thickness: " + thick);
    }
}
class MultiLevelInheritance {
    public static void main(String[] args) {
        WoodBox wb = new WoodBox();

        System.out.println("\nDisplaying Dimensions:");
        wb.display();
    }
}

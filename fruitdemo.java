class Apple {
    void show() {
        System.out.println("This is Apple class show() method");
    }
}
class Banana extends Apple {
    void show() {
        System.out.println("This is Banana class show() method");
    }
}
class Cherry extends Apple {
    void show() {
        System.out.println("This is Cherry class show() method");
    }
}
class FruitDemo {
    public static void main(String[] args) {

        Apple a = new Apple();
        Banana b = new Banana();
        Cherry c = new Cherry();

        a.show();
        b.show();
        c.show();
    }
}

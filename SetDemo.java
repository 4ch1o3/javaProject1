public class SetDemo {
    public static void main(String[] args) {
        Set a = new Set(2, 3);
        // a.insert(2);
        // a.insert(3);

        Set b = new Set(a);

        System.out.println("A = " + a);
        System.out.println("A has " + a.count() +" elements.");
        System.out.println("B = " + b);

    }
}
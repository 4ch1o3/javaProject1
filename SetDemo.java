public class SetDemo {
    public static void main(String[] args) {
        Set a = new Set(2, 3);

        Set b = new Set(a); // not working
        Set c = new Set();

        System.out.println("A = " + a.toString());
        System.out.println("A has " + a.count() +" elements.");
        System.out.println("B = " + b.toString());
        System.out.println("C = " + c.toString());
        System.out.println("5 is an element of A : ");
        a.isElement(5);
        System.out.println("A has 2 as an element?" + a.isElement(2));
        a.delete(1);
        a.delete(3);
        System.out.println("A = " + a.toString());
        
        a.empty();
        System.out.println("A has " + a.count() +" elements.");
        a.insert(2);
        a.insert(3);
        System.out.println("A has " + a.count() +" elements.");

        b.insert(0);
        b.insert(2);
        System.out.println("B is equal to A? " + b.isEqual(a)); // not working

        
        

    } // main
} 
public class SetDemo {
    public static void main(String[] args) {
        Set a = new Set(2, 3);

        Set b = new Set();
        
        // Set c = new Set();

        System.out.println("0th element of A is "+a.access(0));
        System.out.println("A has " + a.count() + " elements.");
        a.insert(2);
        a.insert(5);
        System.out.println("Inserted 2, 5. Now A is " + a);
        System.out.println("Is 5 element of A? " + a.isElement(3));
        System.out.println("Is 5 element of B? " +b.isElement(5));
        
        b.delete(3);
        // System.out.println("Deleted 3. Now B is " + b);

        System.out.println("----");
        
        
        System.out.println("B is equal to A? " + b.isEqual(a));

        b.empty();
        a.empty();
        b.insert(2);
        b.insert(3);
        b.insert(7);
        b.insert(11);
        b.insert(9);
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println("B is subset of A? " + b.isSubset(a));

        System.out.println("union of A and B = " + a.union(b));
        System.out.println("intersection of A and B = " + a.intersection(b));

    } // main
} 
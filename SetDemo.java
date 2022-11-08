public class SetDemo {
    public static void main(String[] args) {
        Set a = new Set(2, 3);
        Set b = new Set(a);
        
        System.out.println("A = " + a);
        System.out.println("B = " + b);

        System.out.println("----------");

        System.out.println("Trying to access index 1 of A : " + a.access(1));
        System.out.println("Trying to access index 2 of A : " + a.access(2));

        System.out.println("----------");

        a.insert(5); System.out.println("Inserted 5 to A");
        a.insert(9); System.out.println("Inserted 9 to A");
        b.insert(4); System.out.println("Inserted 4 to B");
        System.out.println("A = " + a);
        System.out.println("B = " + b);

        System.out.println("----------");

        System.out.println("A has " + a.count() + " elements.");
        System.out.println("B has " + b.count() + " elements.");     
        
        a.empty(); System.out.println("Cleared A");
        System.out.println("A has " + a.count() + " elements.");
 
        System.out.println("----------");

        System.out.println("Deleting 7 from B : ");
        b.delete(7);
        System.out.println("B = " + b);
        System.out.println("B has " + b.count() + " elements.");  
        
        System.out.println("----------");

        a.insert(2);
        a.insert(3);
        a.insert(5);
        a.insert(9);

        System.out.println("Is 5 element of A? : " + a.isElement(5));
        System.out.println("Is 5 element of B? : " + b.isElement(5));

        System.out.println("----------");

        System.out.println("B < A ? : " + b.isSubset(a)); 
        // Is B subset of A?
        System.out.println("A < B ? : " + a.isSubset(b));

        Set c = new Set(2, 3);
        System.out.println("C < A ? : " + c.isSubset(a));
        System.out.println("A < C ? : " + a.isSubset(c));
        
        System.out.println("----------");

        System.out.println("A = B ? : " + a.isEqual(b));
        System.out.println("Deleting 4 from B : "); b.delete(4);
        System.out.println("B = C ? : " + b.isEqual(c));
        b.insert(4);

        System.out.println("----------");

        System.out.println("A = " + a);
        System.out.println("B = " + b);

        System.out.println("A + B = " + a.union(b));
        System.out.println("A * B = " + a.intersection(b));
        System.out.println("A - B = " + a.subtract(b));
        System.out.println("B - A = " + b.subtract(a));
        System.out.println("Symmetric difference of A and B = " + a.symmDiff(b));
    } // main
} 
import java.util.ArrayList;

public class Set {
    ArrayList<Integer> setA = new ArrayList<Integer>();

    // default constructor. construct an empty set
    public Set() {
        setA.toArray().toString();
        
    } // 여긴 뭘 적어야 하는거지?

    // constructs a set with initial elements
    public Set(int... nums) {
        for(int num : nums)
            setA.add(num);
    }

    // copy constructor
    public Set(Set s) { }

    // removes all the elements
    // public void empty() { }

    // returns the number of elements
    public int count() {
        return setA.toArray().length;
    }

    // inserts a number into the set
    public void insert(int num) {
        setA.add(num);
    }

    // deletes the number from the set
    // public void delete(int num) {
    //     if(isElement(num) == true) {
    //         setA.remove(num);
    //     }
    //     else
    //         System.out.println("Error : " + num + " is not an element.");
    // }

    // // // returns true if the number is an element of the set
    // public boolean isElement(int num) {
        
    // }

    // // returns true if "this" is a subset of "s"
    // public boolean isSubset(Set s) { }
    
    // // returns true if the two sets "this" and "s" have the same elements
    // public boolean isEqual(Set s) { }

    // // returns the union of the sets "this" and "s"
    // public Set union(Set s) { }

    // // returns the intersection of the sets "this" and "s"
    // public Set intersection(Set s) { }

    // // returns the set difference "this-s"
    // public Set subtract(Set s) { }

    // // returns the symmetric difference of "this" and "s"
    // public Set symmDiff(Set s) { }

    // // returns the string of the set in {...} notation
    // // {1, 2, 3}, {}
    // public String toString() { }
}
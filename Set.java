import java.util.ArrayList;

// 각 메소드마다 exception catch를 해야하나?
// int형이 아닌 자료가 매개변수로 넘어간다든가

public class Set {
    ArrayList<Integer> setA = new ArrayList<Integer>();

    // default constructor. construct an empty set
    public Set() {
        // setA.toArray().toString();
        // problem - not returning as array
        
    }

    // constructs a set with initial elements
    public Set(int... nums) {
        for(int num : nums)
            setA.add(num);
    }

    // copy constructor
    public Set(Set s) { }

    // removes all the elements
    public void empty() { }

    // returns the number of elements
    public int count() {
        return setA.toArray().length;
    }

    // inserts a number into the set
    public void insert(int num) {
        if(setA.contains(num))
            return;
        else
            setA.add(num);
            // num이 기존에 없던 원소일 경우만 추가
    }

    // deletes the number from the set
    public void delete(int num) {
        if(isElement(num) == true) {
            setA.remove(num);
        }
        else
            System.out.println("Error : " + num + " is not an element.");
    }

    // returns true if the number is an element of the set
    public boolean isElement(int num) {
        boolean tf;
        if(setA.contains(num))
            tf = true;
        else
            tf = false;

        return tf;
    }

    // // returns true if "this" is a subset of "s"
    // public boolean isSubset(Set s) { } // string으로 바꾸고 substring 활용?
    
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

    // returns the string of the set in {...} notation
    // {1, 2, 3}, {}
    // public String toString() { }
}
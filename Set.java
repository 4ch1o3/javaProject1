import java.util.ArrayList;

// 각 메소드마다 exception catch를 해야하나?
// int형이 아닌 자료가 매개변수로 넘어간다든가 할 경우

public class Set {
    ArrayList<Integer> setA = new ArrayList<Integer>();
    Integer[] array = setA.toArray(new Integer[0]);
    

    // default constructor. construct an empty set
    public Set() { }

    // constructs a set with initial elements
    public Set(int... nums) {
        for(int num : nums)
            setA.add(num);
    }

    // copy constructor
    public Set(Set s) { }

    // removes all the elements
    public void empty() {
        setA.clear();
    }

    // returns the number of elements
    public int count() {
        return setA.toArray().length; // 얘는 왜 toArray가 됨?
    }

    // inserts a number into the set
    public void insert(int num) {
        if(setA.contains(num))
            return;
        else
            setA.add(num);
            // adds only if num is not a element of the set
    }

    // deletes the number from the set
    public void delete(int num) { // num is an index
        if(isElement(num) == true) {
            setA.remove(Integer.valueOf(num)); // removes num-th value
        }
        else
            System.out.println(num + " is not an element of this set");
    }

    // returns true if the number is an element of the set
    public boolean isElement(int num) {
        boolean tf;
        if(setA.contains(num)) // checks if the set has the value
            tf = true;
        else
            tf = false;

        return tf;
    }

    // returns true if "this" is a subset of "s"
    public boolean isSubset(Set s) {
        boolean tf = false;
        for(Integer i : setA) {
            // 처리 어케할거임?
        }
        return tf;
    }
    
    // returns true if the two sets "this" and "s" have the same elements
    public boolean isEqual(Set s) { // equals 메소드 사용 불가
        boolean tf;
        // 
        return tf;
    }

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
    
    public String toString() {
        String setStr = setA.toString();
        String temp1 = setStr.replace("[", "{");
        String temp2 = temp1.replace("]", "}");
        String setString = temp2;
        return setString;        
    }
}
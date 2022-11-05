import java.util.ArrayList;
import java.util.List;

// 각 메소드마다 exception catch를 해야하나?
// int형이 아닌 자료가 매개변수로 넘어간다든가 할 경우
// IndexOutOfBoundException

public class Set {
    List<Integer> setA = new ArrayList<Integer>();
    Integer[] array = setA.toArray(new Integer[0]);
    

    // default constructor. construct an empty set
    public Set() {
        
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
        return setA.toArray().length; // 얘는 왜 toArray가 됨?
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
    public void delete(int num) { // 인덱스로 넘어옴??
        if(isElement(num) == true) {
            setA.remove(num);
        }
        else
            System.out.println(isElement(num));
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
    // public String toString() {}
}
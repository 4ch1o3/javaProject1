import java.util.ArrayList;

// 각 메소드마다 exception catch를 해야하나?
// int형이 아닌 자료가 매개변수로 넘어간다든가 할 경우
// ArrayList 내부의 값을 접근하는 메소드 필요


public class Set {
    ArrayList<Integer> set = new ArrayList<Integer>();
    // Integer[] array = set.toArray(new Integer[0]);
    

    // default constructor. construct an empty set
    // public Set() {
    //     this.set.
    // }

    // constructs a set with initial elements
    public Set(int... nums) {
        for(int num : nums)
            this.set.add(num);
    }

    // copy constructor
    public Set(Set s) {
        
    }

    // removes all the elements
    public void empty() {
        set.clear();
    }

    // returns the number of elements
    public int count() {
        return set.toArray().length; // 얘는 왜 toArray가 됨?
    }

    // inserts a number into the set
    public void insert(int num) {
        if(set.contains(num))
            return;
        else
            set.add(num);
            // adds only if num is not a element of the set
    }

    // deletes the number from the set
    public void delete(int num) { // num is an index
        if(isElement(num) == true) {
            set.remove(Integer.valueOf(num)); // removes num-th value
        }
        else
            System.out.println(num + " is not an element of this set");
    }

    // returns true if the number is an element of the set
    public boolean isElement(int num) {
        boolean tf;
        if(set.contains(num)) // checks if the set has the value
            tf = true;
        else
            tf = false;

        return tf;
    }

    //returns true if "this" is a subset of "s"
    public boolean isSubset(Set s) {
        boolean tf = false;
        
        return tf;
    }
    
    // returns true if the two sets "this" and "s" have the same elements
    public boolean isEqual(Set s) { // equals 메소드 사용 불가
        boolean tf = false;
        for (int i=0; i<set.toArray().length; i++) 
        {
            // if(this.isElement(i) == ); {
            //     tf = true;
            //     continue;
            // }
        }

        return tf;
    }

    // returns the union of the sets "this" and "s"
    public Set union(Set s) {
        Set aub = new Set();
        //
        return aub;
    }

    // returns the intersection of the sets "this" and "s"
    public Set intersection(Set s) { 
        Set aib = new Set();
        //
        return aib;
    }

    // returns the set difference "this-s"
    public Set subtract(Set s) {
        Set aminb = new Set();
        //
        return aminb;
    }

    // returns the symmetric difference of "this" and "s"
    public Set symmDiff(Set s) {
        Set asymdb = new Set();
        //
        return asymdb;
    } // aub - aib

    // returns the string of the set in {...} notation
    // {1, 2, 3}, {}
    public String toString() {
        String setStr = set.toString();
        String temp1 = setStr.replace("[", "{");
        String temp2 = temp1.replace("]", "}");
        // replaces [ and ] to { and }, to show as a set notation
        String setString = temp2;
        return setString;        
    }
}
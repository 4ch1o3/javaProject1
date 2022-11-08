import java.util.ArrayList;

// 각 메소드마다 exception catch를 해야하나?
// int형이 아닌 자료가 매개변수로 넘어간다든가 할 경우

public class Set {
    ArrayList<Integer> elements = new ArrayList<Integer>();
    
    // default constructor. construct an empty elements
    public Set() { }

    // constructs a elements with initial elements
    public Set(int... nums) {
        for(int num : nums)
            this.elements.add(num);
        System.out.println("int");
    }

    // copy constructor
    public Set(Set s) {
        this.elements = s.elements;
        System.out.println("set");
    }

    // indexoutofbound exception catch ??
    public int access(int n) { // access to the element in n-th 
        return this.elements.get(n);
    }

    // removes all the elements
    public void empty() {
        elements.clear();
    }

    // returns the number of elements
    public int count() {
        return elements.toArray().length;
    }

    // inserts a number into the elements
    public void insert(int num) {
        if(elements.contains(num))
            return;
        else
            elements.add(num);
            // adds only if num is not a element of the elements
    }

    // deletes the number from the elements
    public void delete(int num) { // num is an index
        if(isElement(num) == true) {
            elements.remove(Integer.valueOf(num)); // removes num-th value
        }
        else
            System.out.println(num + " is not an element of this elements");
    }

    // returns true if the number is an element of the elements
    public boolean isElement(int num) {
        boolean tf;
        if(elements.contains(num)) // checks if the elements has the value
            tf = true;
        else
            tf = false;

        return tf;
    }

    // returns true if "this" is a subset of "s"
    public boolean isSubset(Set s) {
        boolean tf = false;
        // initialize as false to stop at the point that tf becomes true
        if(this.count() == 0)
            tf = true; // an empty set is a subset of every set
        // else if(this.isEqual(s) == true) // an equal set is a subset of the set
        //     tf = true;
        // 굳이 필요하지 않은 부분인듯
        else { // if "this" is not empty and inequal to "s" at the same time
            for(int i=0; i<this.elements.toArray().length; i++)
            {
                for(int j=0; j<s.elements.toArray().length; j++)
                {
                    if(this.elements.get(i) != s.elements.get(j)) {
                        tf = false;
                        continue;
                    }
                    else {
                        tf = true;
                        break;
                    }
                    // compare the element values regardless of the order
                }
                if(tf == true)
                    continue; // keeps checking the other elements
                else
                    break; // the comparing set has inequal value         
            }
        } // isEqual의 else와 똑같은데, 줄일 수 있는 방법이 없나?
        return tf;
    }
    
    // returns true if the two sets "this" and "s" have the same elements
    public boolean isEqual(Set s) {
        boolean tf = true;
        // initialize as true to stop at the point that tf becomes false
        System.out.println(this.elements.toArray().length+","+s.elements.toArray().length);
        if(this.elements.toArray().length != s.elements.toArray().length)
            tf = false;
            // if the length of sets are different, they cannot be equal
        else {
            for(int i=0; i<this.elements.toArray().length; i++)
            {
                for(int j=0; j<s.elements.toArray().length; j++)
                {
                    if(this.elements.get(i) != s.elements.get(j)) {
                        tf = false;
                        continue;
                    }
                    else {
                        tf = true;
                        break;
                    } // compare the element values regardless of the order
                }
                if(tf == true)
                    continue; // keeps checking the other elements
                else
                    break; // the comparing set has inequal value         
            }
        }
        return tf;
    }

    // returns the union of the sets "this" and "s"
    public Set union(Set s) {
        Set aub = new Set();
        // saves the result in aub.elements (ArrayList<Integer>)

        return aub;
    }

    // returns the intersection of the sets "this" and "s"
    public Set intersection(Set s) { 
        Set aib = new Set();
        //
        return aib;
    }

    // returns the elements difference "this-s"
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

    // returns the string of the elements in {...} notation
    // {1, 2, 3}, {}
    public String toString() {
        String setStr = elements.toString();
        String temp1 = setStr.replace("[", "{");
        String temp2 = temp1.replace("]", "}");
        // replaces [ and ] to { and }, to show as a elements notation
        String setString = temp2;
        return setString;        
    }
}
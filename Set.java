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
        }

    // copy constructor
    public Set(Set s) { // need fix
        this.elements = s.elements;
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
            System.out.println("Deleted "+num+". Now the elements are "+this);
        }
        else
            System.out.println(num + " is not an element of this set.");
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
        else { // if "this" is not empty and inequal to "s" at the same time
            for(int i=0; i<this.elements.toArray().length; i++)
            {
                if(s.isElement(this.elements.get(i)) == true)
                    tf = true;
            } // subset when every element of "this" is also element of "s"     
    }
        return tf;
    }
    
    // returns true if the two sets "this" and "s" have the same elements
    public boolean isEqual(Set s) {
        boolean tf = true;
        // initialize as true to stop at the point that tf becomes false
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
        for(int i=0; i<this.elements.toArray().length; i++)
            aub.insert(this.elements.get(i));
        for(int i=0; i<s.elements.toArray().length; i++)
            aub.insert(s.elements.get(i));
        return aub;
    }

    // returns the intersection of the sets "this" and "s"
    public Set intersection(Set s) { 
        Set aib = new Set();
        // saves the result in aib.elements (ArrayList<Integer>)
        for(int i=0; i<s.elements.toArray().length; i++) {
            if(this.isElement(s.elements.get(i)))
                aib.insert(s.elements.get(i));
            }
        return aib;
    }

    // returns the elements difference "this-s"
    public Set subtract(Set s) {
        Set aminb = new Set();
        // saves the result in aminb.elements (ArrayList<Integer>)
        // a (or b) - aib
        
        return aminb;
    }

    // returns the symmetric difference of "this" and "s"
    public Set symmDiff(Set s) {
        Set asymdb = new Set();
        // saves the result in asymdb.elements (ArrayList<Integer>)
        // aub - aib

        return asymdb;
    }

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
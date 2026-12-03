import java.util.*;
public class vector{
    public static void main(String[]args){
        System.out.println("vector");

        Vector<Integer>vector=new Vector<>();
        vector.add(10);
        vector.add(20);

    }
}


/*
========================================
            JAVA VECTOR
========================================

1. WHAT IS VECTOR?
   - Vector is a class in Java Collection Framework.
   - It stores multiple elements dynamically.
   - It maintains insertion order.
   - It allows duplicate elements.
   - It allows null values.
   - Vector is synchronized (thread-safe).

2. PACKAGE
   import java.util.Vector;

3. DECLARATION
   Vector<Integer> list = new Vector<>();

4. IMPORTANT FEATURES
   - Dynamic array.
   - Maintains insertion order.
   - Allows duplicate values.
   - Supports index-based access.
   - Thread-safe because its methods are synchronized.
   - Slower than ArrayList in many single-threaded situations.

5. IMPORTANT METHODS

   add(element)       : Adds an element.
   add(index, element): Adds at a specific index.
   get(index)         : Returns an element.
   set(index, value)  : Updates an element.
   remove(index)      : Removes element by index.
   remove(object)     : Removes a specific object.
   size()             : Returns number of elements.
   capacity()         : Returns current capacity.
   isEmpty()          : Checks whether Vector is empty.
   contains(value)    : Checks whether element exists.
   firstElement()     : Returns first element.
   lastElement()      : Returns last element.
   elementAt(index)   : Returns element at index.
   clear()            : Removes all elements.
   ensureCapacity(n)  : Ensures minimum capacity.
   trimToSize()       : Reduces capacity to current size.

6. DEFAULT CAPACITY
   - Default initial capacity is 10.
   - When capacity is full, it normally doubles.
   - Example: 10 -> 20 -> 40 -> 80.

7. VECTOR VS ARRAYLIST

   Vector:
   - Synchronized.
   - Thread-safe.
   - Generally slower due to synchronization.

   ArrayList:
   - Not synchronized by default.
   - Not thread-safe by default.
   - Generally faster in single-threaded applications.

8. ITERATION
   - for loop
   - for-each loop
   - Iterator
   - ListIterator
   - Enumeration

9. IMPORTANT POINT
   Vector implements the List interface.
   It is a legacy class in Java.
   Prefer ArrayList when synchronization is not required.

========================================
*/
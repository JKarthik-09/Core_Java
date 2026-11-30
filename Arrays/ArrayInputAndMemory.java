
package Arrays;

import java.util.Arrays;
import java.util.Scanner;

/*
================================================================================
                  JAVA ARRAYS: MEMORY, REFERENCES AND INPUT
================================================================================

Author  : J Karthik
Purpose : Understanding how arrays work internally, how array references
          behave, how Java initializes array elements, and how to accept
          user input into arrays.

TOPICS COVERED:

01. Understanding Arrays as Objects
02. Reference Variables and Array Objects
03. Stack and Heap Memory (Conceptual Model)
04. Array Declaration vs Array Object Creation
05. Primitive Arrays vs Reference-Type Arrays
06. Default Values in Arrays
07. Understanding null
08. Creating Arrays Dynamically using new
09. Taking User Input using Scanner
10. Traversing Input Arrays
11. Printing Arrays using Arrays.toString()
12. Modifying Array Elements
13. Reference Assignment and Shared Arrays
14. Creating Independent Array Copies
15. Common Mistakes and Important Observations

================================================================================
*/


public class ArrayInputAndMemory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        // =========================================================================
        // 01. UNDERSTANDING ARRAYS AS OBJECTS
        // =========================================================================

        /*
            Before understanding how arrays work internally,
            let's understand why we need them.

            Consider:

            int rollNumber = 24;

            String studentName = "Datta";

            Here, we are storing individual values in separate variables.

            But what if we want to store multiple roll numbers,
            multiple names or multiple marks?

            Declaring individual variables for every value would
            become difficult to manage.

            Therefore, Java provides a data structure called ARRAY.

            An ARRAY is a fixed-size object that stores multiple
            elements of the same component type.

            IMPORTANT:

            Arrays in Java are OBJECTS.

            This means that when we create an array, we create an
            array object, and the variable associated with it
            stores a REFERENCE to that object.

            Example:

            int[] arr = new int[5];

            Here:

            int[]  -> Array reference variable type.
            arr    -> Reference variable.
            new    -> Keyword used to create the array object.
            int    -> Component type of the array.
            [5]    -> Number of elements.

            We will understand this relationship in the next section.
        */


        // =========================================================================
        // 02. REFERENCE VARIABLES AND ARRAY OBJECTS
        // =========================================================================

        /*
            In Java, when we create an object, we generally work with
            a reference variable that refers to that object.

            Consider:

            int[] arr = new int[5];

            We can divide this statement into two parts:

            PART 1: REFERENCE DECLARATION

            int[] arr;

            Here, we declare a variable capable of storing
            a reference to an integer array.

            PART 2: OBJECT CREATION

            new int[5];

            Here, we create an integer array object containing
            five elements.

            The reference variable arr is then assigned the
            reference to this newly created array.


            CONCEPTUAL REPRESENTATION:

                Reference Variable             Array Object

                     arr  --------------------> [0][0][0][0][0]


            IMPORTANT:

            The variable arr does not directly contain all
            five integer elements.

            It holds a reference to the array object.

            Also, remember that arr is a local variable here.

            A local variable does not automatically receive
            a default value. It must be initialized before use.

            In this example, arr receives a reference through
            the assignment expression.
        */


        int[] arr = new int[5];


        // =========================================================================
        // 03. UNDERSTANDING STACK AND HEAP MEMORY
        // =========================================================================

        /*
            To understand object creation, we commonly use
            a conceptual memory model involving STACK and HEAP.

            A) STACK MEMORY

               The stack is associated with method execution.

               It contains method frames, local variables and
               other execution-related information.

               For learning purposes, we can visualize the local
               reference variable arr as being associated with
               the main() method's stack frame.


            B) HEAP MEMORY

               The heap is the memory area used for allocating
               objects and arrays in the JVM's conceptual model.

               When we write:

               new int[5];

               An array object is created.

               Its elements are stored as part of that array object.


            CONCEPTUAL REPRESENTATION:

               MAIN METHOD / STACK FRAME

               +----------------------+
               | arr = reference -----|---------+
               +----------------------+         |
                                                |
                                                v
                                          HEAP MEMORY

                                      +-------------------+
                                      |    ARRAY OBJECT   |
                                      +-------------------+
                                      |         0         |
                                      |         0         |
                                      |         0         |
                                      |         0         |
                                      |         0         |
                                      +-------------------+


            IMPORTANT TECHNICAL NOTE:

            This stack-and-heap diagram is a learning model.

            The Java language specification does not require
            every local variable to physically reside on the
            stack or every object to physically reside on the heap.

            JVM implementations can optimize memory allocation
            and object storage.

            For learning Java references and object behaviour,
            this conceptual model is useful.
        */


        // =========================================================================
        // 04. ARRAY DECLARATION VS ARRAY OBJECT CREATION
        // =========================================================================

        /*
            Let's understand the difference between declaring
            an array reference and creating an array object.

            DECLARATION:

            int[] numbers;

            No array object is created by this statement.

            OBJECT CREATION:

            numbers = new int[5];

            Now an array object containing five elements is created.

            COMBINED DECLARATION AND CREATION:

            int[] numbers = new int[5];

            Both operations happen in one statement.

            IMPORTANT:

            The size of an array is fixed after its creation.

            If we create:

            int[] numbers = new int[5];

            We cannot increase its length to 10 later.

            We would need to create another array object
            to accommodate more elements.
        */


        int[] numbers;

        numbers = new int[5];


        // =========================================================================
        // 05. PRIMITIVE ARRAYS VS REFERENCE-TYPE ARRAYS
        // =========================================================================

        /*
            Java supports arrays containing primitive values
            as well as arrays containing object references.

            A) PRIMITIVE ARRAY

               Example:

               int[] numbers = new int[5];

               This array contains five primitive integer elements.

               The elements directly hold integer values.


            B) REFERENCE-TYPE ARRAY

               Example:

               String[] names = new String[5];

               This array contains five slots capable of holding
               references to String objects.

               Initially, all five slots contain null.


            IMPORTANT DISTINCTION:

            An int[] is itself an object.

            However, its individual elements are primitive int values.

            A String[] is also an array object.

            Its individual elements are references to String objects.

            Therefore, do not confuse:

            Array object type
            with
            Component data type.
        */


        int[] primitiveArray = new int[5];

        String[] referenceArray = new String[5];


        // =========================================================================
        // 06. DEFAULT VALUES IN ARRAYS
        // =========================================================================

        /*
            When an array object is created using the new keyword,
            Java automatically initializes all its elements.

            The default value depends on the component type.


            DEFAULT VALUES:

            byte       -> 0
            short      -> 0
            int        -> 0
            long       -> 0L
            float      -> 0.0f
            double     -> 0.0d
            char       -> '\u0000'
            boolean    -> false

            REFERENCE TYPES:

            String     -> null
            Objects    -> null
            Other reference types -> null


            EXAMPLE 1:

            int[] arr = new int[5];

            Result:

            [0, 0, 0, 0, 0]


            EXAMPLE 2:

            String[] arr = new String[5];

            Result:

            [null, null, null, null, null]


            WHY THE DIFFERENCE?

            An integer array contains primitive integer slots.

            A String array contains reference slots.

            Primitive slots receive their primitive default values.

            Reference slots receive null because they initially
            do not refer to any object.


            IMPORTANT:

            null is not the same as 0.

            null means that a reference does not currently refer
            to an object.
        */


        int[] defaultIntArray = new int[5];

        String[] defaultStringArray = new String[5];

        boolean[] defaultBooleanArray = new boolean[5];


        System.out.println("\nDefault Integer Array:");

        System.out.println(Arrays.toString(defaultIntArray));


        System.out.println("\nDefault String Array:");

        System.out.println(Arrays.toString(defaultStringArray));


        System.out.println("\nDefault Boolean Array:");

        System.out.println(Arrays.toString(defaultBooleanArray));


        // =========================================================================
        // 07. UNDERSTANDING NULL
        // =========================================================================

        /*
            null is a special literal in Java.

            It represents the absence of an object reference.

            Consider:

            String[] names = new String[3];

            The array object exists.

            But its elements initially contain null.

            This means:

            The array exists.
            The reference slots exist.
            But the slots do not yet refer to String objects.


            IMPORTANT DISTINCTION:

            CASE 1:

            String[] names = new String[3];

            Here:
            - An array object exists.
            - It has three elements.
            - Each element initially contains null.


            CASE 2:

            String[] names = null;

            Here:
            - No array object has been assigned to names.
            - The reference variable itself contains null.
            - Accessing names.length causes NullPointerException.


            Therefore:

            An array containing null elements is different
            from a null array reference.
        */


        String[] names = new String[3];

        String[] nullArray = null;


        System.out.println("\nString array:");

        System.out.println(Arrays.toString(names));

        System.out.println("Is the array reference null? " +
                (nullArray == null));


        // =========================================================================
        // 08. CREATING ARRAYS DYNAMICALLY USING NEW
        // =========================================================================

        /*
            So far, we have created arrays using a fixed size.

            But what if the user wants to decide the array size?

            For example:

            The user wants to store 5 elements.

            Another user wants to store 10 elements.

            We can accept the size from the user and create
            the array dynamically at runtime.

            Example:

            System.out.print("Enter array size: ");

            int size = sc.nextInt();

            int[] arr = new int[size];

            Here, the size is determined by the input provided
            during program execution.

            IMPORTANT:

            Dynamically determining the size does not mean
            that the array can grow later.

            The array's length remains fixed after creation.
        */


        System.out.print("\nEnter the size of an integer array: ");

        int size = sc.nextInt();

        if (size < 0) {

            System.out.println("Array size cannot be negative.");

        } else {

            int[] dynamicArray = new int[size];

            System.out.println("Array created successfully.");

            System.out.println("Array length: " +
                    dynamicArray.length);

        }


        // =========================================================================
        // 09. TAKING USER INPUT USING SCANNER
        // =========================================================================

        /*
            Java provides the Scanner class to accept input
            from the user.

            IMPORT:

            import java.util.Scanner;

            OBJECT CREATION:

            Scanner sc = new Scanner(System.in);

            System.in represents the standard input stream,
            generally the keyboard.

            Scanner provides methods to read different data types.

            COMMON METHODS:

            nextInt()    -> Reads an integer.
            nextDouble() -> Reads a double.
            nextFloat()  -> Reads a float.
            nextBoolean()-> Reads a boolean.
            next()       -> Reads one token.
            nextLine()   -> Reads an entire line.


            ARRAY INPUT:

            Suppose we want to store five integers.

            STEP 1:

            Create an array.

            int[] nums = new int[5];


            STEP 2:

            Use a loop to accept values.

            for(int i = 0; i < nums.length; i++) {

                nums[i] = sc.nextInt();

            }


            UNDERSTANDING:

            nums[i] = sc.nextInt();

            Reads an integer from the user and stores it
            at the current index of the array.

            Every loop iteration stores one value.

            Therefore, five iterations fill all five positions.
        */


        int[] nums = new int[5];

        System.out.println("\nEnter five integer values:");

        for (int i = 0; i < nums.length; i++) {

            System.out.print("Enter element at index " + i + ": ");

            nums[i] = sc.nextInt();

        }


        // =========================================================================
        // 10. TRAVERSING INPUT ARRAYS
        // =========================================================================

        /*
            After accepting input, we may want to display
            every element stored in the array.

            We can use the traditional for loop.

            Example:

            for(int i = 0; i < nums.length; i++) {

                System.out.println(nums[i]);

            }

            This is called ARRAY TRAVERSAL.

            We visit each element one after another.

            The index is useful because it tells us
            the exact position of the element.
        */


        System.out.println("\nThe entered integer values are:");

        for (int i = 0; i < nums.length; i++) {

            System.out.println(
                    "Index " + i + " : " + nums[i]
            );

        }


        // =========================================================================
        // 11. PRINTING ARRAYS USING Arrays.toString()
        // =========================================================================

        /*
            Java provides a utility class called Arrays.

            It belongs to the java.util package.

            Import:

            import java.util.Arrays;

            One commonly used method is:

            Arrays.toString(arrayName);

            WHY DO WE NEED IT?

            If we directly write:

            System.out.println(nums);

            Java does not print the actual contents of the array.

            Instead, it prints a representation of the array object,
            commonly including its type and identity hash code.

            Therefore, we use Arrays.toString() to display
            the elements in a readable format.


            EXAMPLE:

            int[] nums = {10, 20, 30, 40, 50};

            System.out.println(Arrays.toString(nums));


            OUTPUT:

            [10, 20, 30, 40, 50]


            Arrays.toString() automatically:

            1. Adds square brackets.
            2. Separates elements using commas.
            3. Converts the array contents into a readable String.


            IMPORTANT:

            Arrays.toString() is designed for one-dimensional arrays.

            For nested arrays, use Arrays.deepToString().
        */


        System.out.println("\nPrinting the array using Arrays.toString():");

        System.out.println(Arrays.toString(nums));


        // =========================================================================
        // 12. MODIFYING ARRAY ELEMENTS
        // =========================================================================

        /*
            Once an array has been created and initialized,
            we can modify its individual elements.

            SYNTAX:

            arrayName[index] = newValue;

            Example:

            nums[1] = 999;

            This replaces the existing element at index 1.

            IMPORTANT:

            We are modifying the existing array object.

            We are NOT creating another array.

            The length of the array also remains unchanged.
        */


        System.out.println("\nBefore modification:");

        System.out.println(Arrays.toString(nums));


        nums[1] = 999;


        System.out.println("After modification:");

        System.out.println(Arrays.toString(nums));


        // =========================================================================
        // 13. REFERENCE ASSIGNMENT AND SHARED ARRAYS
        // =========================================================================

        /*
            This is an important concept when working with Java objects.

            Consider:

            int[] a = {10, 20, 30};

            int[] b = a;

            What happens here?

            We are NOT creating a new array for b.

            Instead, we are assigning the reference of a to b.

            Therefore, both variables refer to the SAME array object.


            CONCEPTUAL REPRESENTATION:

                   a --------+
                             |
                             v
                         +-------+
                         |  10   |
                         |  20   |
                         |  30   |
                         +-------+
                             ^
                             |
                   b --------+


            Now consider:

            b[0] = 100;

            Since both a and b refer to the same array,
            accessing a[0] also gives 100.

            IMPORTANT:

            Reference assignment does not create a separate copy
            of the original array.
        */


        int[] a = {10, 20, 30};

        int[] b = a;

        b[0] = 100;


        System.out.println("\nReference Assignment:");

        System.out.println("Array a: " + Arrays.toString(a));

        System.out.println("Array b: " + Arrays.toString(b));


        // =========================================================================
        // 14. CREATING INDEPENDENT ARRAY COPIES
        // =========================================================================

        /*
            What if we want to create another array with the
            same values but independent memory?

            We need to create a separate array object and copy
            the elements.

            METHOD 1: MANUAL COPYING

            int[] original = {10, 20, 30};

            int[] copy = new int[original.length];

            for(int i = 0; i < original.length; i++) {

                copy[i] = original[i];

            }


            METHOD 2: Arrays.copyOf()

            int[] copy = Arrays.copyOf(original, original.length);


            METHOD 3: clone()

            int[] copy = original.clone();


            These methods create a new array for a one-dimensional
            array of primitive values.

            Changes made to the copied primitive array do not
            affect the original array.


            IMPORTANT:

            For arrays containing object references or nested arrays,
            these methods perform shallow copies.

            The referenced objects or inner arrays are still shared.
            We will study this in a separate reference and copying lesson.
        */


        int[] original = {10, 20, 30};

        int[] copy = Arrays.copyOf(original, original.length);

        copy[0] = 999;


        System.out.println("\nIndependent Array Copy:");

        System.out.println("Original: " +
                Arrays.toString(original));

        System.out.println("Copy: " +
                Arrays.toString(copy));


        // =========================================================================
        // 15. COMMON MISTAKES AND IMPORTANT OBSERVATIONS
        // =========================================================================

        /*
            1. Arrays in Java are objects.

            2. Array variables store references to array objects.

            3. Array creation is performed using the new keyword
               or an array initializer.

            4. An array reference and an array object are different things.

            5. Primitive arrays store primitive values.

            6. Reference-type arrays store object references.

            7. Primitive array elements receive primitive default values.

            8. Reference array elements receive null by default.

            9. null and an empty array are not the same.

            10. Array size is fixed after creation.

            11. Scanner.nextInt() reads integer input.

            12. Arrays.toString() prints a readable representation
                of a one-dimensional array.

            13. Assigning one array reference to another does not
                create a new array object.

            14. Arrays.copyOf() creates a new array.

            15. Always make sure that the array reference is not null
                before accessing its elements.

            16. Always make sure that the index is within the
                valid array range.

            17. Scanner.next() reads a token, whereas nextLine()
                reads the remaining line.

        */


        System.out.println("\n============================================");

        System.out.println("ARRAY MEMORY, REFERENCES AND INPUT COMPLETED!");

        System.out.println("============================================");


        sc.close();

    }

}

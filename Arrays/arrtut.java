
package Arrays;

/*
================================================================================
                           JAVA ARRAY BASICS
================================================================================

Author  : J Karthik
Purpose : Understanding the fundamentals of Arrays in Java.

TOPICS COVERED:

01. Why do we need Arrays?
02. What is an Array?
03. Array Declaration
04. Array Creation
05. Array Initialization
06. Different Ways of Creating Arrays
07. Understanding Array Indexing
08. Accessing Array Elements
09. Modifying Array Elements
10. Array Length
11. Array Traversal using For Loop
12. Array Traversal using Enhanced For Loop
13. Default Values in Arrays
14. Important Observations

================================================================================
*/


public class arrtut {

    public static void main(String[] args) {


        // =========================================================================
        // 01. WHY DO WE NEED ARRAYS?
        // =========================================================================

        /*
            Consider a situation where we need to store the roll numbers
            of five different students.

            Without using arrays, we can declare individual variables.

            int roll1 = 12;
            int roll2 = 13;
            int roll3 = 14;
            int roll4 = 15;
            int roll5 = 16;

            This approach works perfectly fine.

            But imagine storing the roll numbers of 100 or 1000 students.

            Declaring and managing individual variables would become
            difficult, repetitive and inefficient.

            We need a better approach.

            This is where ARRAYS come into the picture.

            An array allows us to store multiple values of the same
            component type using a single reference variable.

            Instead of creating 100 individual variables, we can
            create one array capable of storing 100 elements.
        */


        // =========================================================================
        // 02. WHAT IS AN ARRAY?
        // =========================================================================

        /*
            An ARRAY is a fixed-size object that stores multiple elements
            of the same component type.

            IMPORTANT CHARACTERISTICS:

            1. An array can store multiple values.
            2. Array elements have the same component type.
            3. Array elements are accessed using indexes.
            4. Array indexing starts from ZERO.
            5. An array has a fixed length after its creation.
            6. Arrays in Java are objects.

            Example:

            int[] rollNumbers = {12, 13, 14, 15, 16};

            Here, rollNumbers represents an integer array.

            Conceptual representation:

            INDEX:       0      1      2      3      4

                       +------+------+------+------+------+
            ELEMENT:   |  12  |  13  |  14  |  15  |  16  |
                       +------+------+------+------+------+

            Each element can be accessed independently through its index.
        */


        // =========================================================================
        // 03. ARRAY DECLARATION
        // =========================================================================

        /*
            Before creating an array, we need to declare an array reference.

            SYNTAX:

            datatype[] arrayName;

            Example:

            int[] numbers;

            UNDERSTANDING THE SYNTAX:

            int       -> Component data type of the array.
            []        -> Indicates an array reference.
            numbers   -> Name of the reference variable.

            IMPORTANT:

            At this stage, we have only declared the reference variable.

            We have NOT created an array object yet.

            Therefore, numbers does not currently refer to an array.
        */


        int[] numbers;


        // =========================================================================
        // 04. ARRAY CREATION
        // =========================================================================

        /*
            After declaring an array reference, we can create an array object.

            SYNTAX:

            arrayName = new datatype[size];

            Example:

            numbers = new int[5];

            UNDERSTANDING THE SYNTAX:

            new       -> Keyword used to create an object.
            int       -> Component data type.
            [5]       -> Number of elements the array can contain.

            Here, we create an integer array containing five elements.

            Since we have not manually assigned any values,
            Java initializes all integer elements to their default value 0.

            The array reference numbers now refers to this newly
            created array object.
        */


        numbers = new int[5];


        // =========================================================================
        // 05. ARRAY INITIALIZATION
        // =========================================================================

        /*
            Array initialization means assigning values to array elements.

            We can initialize individual elements using their indexes.

            SYNTAX:

            arrayName[index] = value;

            Example:

            numbers[0] = 12;
            numbers[1] = 13;
            numbers[2] = 14;
            numbers[3] = 15;
            numbers[4] = 16;

            Now our array contains:

            INDEX:       0      1      2      3      4

            ELEMENT:     12     13     14     15     16
        */


        numbers[0] = 12;
        numbers[1] = 13;
        numbers[2] = 14;
        numbers[3] = 15;
        numbers[4] = 16;


        // =========================================================================
        // 06. DIFFERENT WAYS OF CREATING ARRAYS
        // =========================================================================

        /*
            Java provides different ways to declare, create and initialize
            arrays.

            METHOD 1: DECLARATION + CREATION + INITIALIZATION

            int[] arr = new int[5];

            Here:
            - An array reference is declared.
            - An array object is created.
            - Five elements are allocated.
            - All elements receive default value 0.


            METHOD 2: INITIALIZATION USING ARRAY INITIALIZER

            int[] arr = {10, 20, 30, 40, 50};

            Here:
            - Java creates the array.
            - Java determines the size automatically.
            - The specified values are assigned to the elements.

            Total elements = 5


            METHOD 3: DECLARATION AND CREATION SEPARATELY

            int[] arr;

            arr = new int[5];

            Both statements together declare the reference
            and create the array object.

            IMPORTANT:

            The shorthand initializer:

            int[] arr = {10, 20, 30};

            cannot be used as a standalone assignment after
            the reference has already been declared.

            For example:

            int[] arr;
            arr = {10, 20, 30};  // INVALID

            Instead, use:

            int[] arr;
            arr = new int[]{10, 20, 30};  // VALID
        */


        int[] arr1 = new int[5];

        int[] arr2 = {10, 20, 30, 40, 50};

        int[] arr3;

        arr3 = new int[]{100, 200, 300};


        // =========================================================================
        // 07. UNDERSTANDING ARRAY INDEXING
        // =========================================================================

        /*
            Array elements are accessed through a concept called INDEXING.

            SYNTAX:

            arrayName[index];

            In Java, indexing starts from ZERO.

            Consider:

            int[] marks = {80, 85, 90, 95, 100};

            Total elements = 5

            Valid indexes:

            0, 1, 2, 3, 4

            GENERAL FORMULA:

            First index = 0

            Last index = array.length - 1

            Therefore:

            Last index = 5 - 1 = 4

            IMPORTANT DISTINCTION:

            The number of elements and the last index are different.

            Number of elements = 5
            Last index         = 4

            This is because the indexing starts from zero.
        */


        int[] marks = {80, 85, 90, 95, 100};


        // =========================================================================
        // 08. ACCESSING ARRAY ELEMENTS
        // =========================================================================

        /*
            We can access individual array elements by specifying
            their corresponding indexes.

            SYNTAX:

            arrayName[index];

            Example:

            marks[0] -> 80
            marks[1] -> 85
            marks[2] -> 90
            marks[3] -> 95
            marks[4] -> 100

            We can directly use these values in expressions,
            calculations and print statements.
        */


        System.out.println("First element: " + marks[0]);

        System.out.println("Third element: " + marks[2]);

        System.out.println("Last element: " + marks[4]);


        // =========================================================================
        // 09. MODIFYING ARRAY ELEMENTS
        // =========================================================================

        /*
            Array elements are mutable.

            This means we can modify their values after the array
            has been created.

            SYNTAX:

            arrayName[index] = newValue;

            Example:

            marks[0] = 99;

            Initially:

            marks[0] = 80

            After modification:

            marks[0] = 99

            IMPORTANT:

            Modifying an array element does not create a new array.

            It simply changes the value stored at that particular index.

            Also, the array's length remains unchanged.
        */


        System.out.println("\nBefore modification: " + marks[0]);

        marks[0] = 99;

        System.out.println("After modification: " + marks[0]);


        // =========================================================================
        // 10. ARRAY LENGTH
        // =========================================================================

        /*
            Every Java array contains a built-in property called length.

            SYNTAX:

            arrayName.length

            It returns the total number of elements in the array.

            Example:

            int[] arr = {10, 20, 30, 40, 50};

            arr.length = 5

            IMPORTANT:

            length is a PROPERTY, not a METHOD.

            Correct:
            arr.length

            Incorrect:
            arr.length()

            DIFFERENCE:

            Arrays use .length

            Strings use .length()

            Array length is fixed after creation.
        */


        System.out.println("\nTotal elements: " + marks.length);


        // =========================================================================
        // 11. ARRAY TRAVERSAL USING FOR LOOP
        // =========================================================================

        /*
            Array Traversal means visiting each element of an array
            one after another.

            We generally use loops to perform array traversal.

            WHY DO WE NEED TRAVERSAL?

            Imagine an array containing 1000 elements.

            Accessing each element manually would be repetitive.

            Instead, we can use a loop to automatically visit
            every element.

            SYNTAX:

            for(initialization; condition; update) {

                // statements

            }

            ARRAY TRAVERSAL:

            for(int i = 0; i < arr.length; i++) {

                System.out.println(arr[i]);

            }


            UNDERSTANDING THE LOOP:

            int i = 0;

            We initialize the counter at index 0.

            i < arr.length;

            The loop continues as long as the current index
            is smaller than the total number of elements.

            i++;

            After every iteration, the counter increases by 1.


            WHY NOT USE i <= arr.length?

            Because array indexing starts from zero.

            If length = 5:

            Valid indexes = 0, 1, 2, 3, 4

            When i becomes 5, accessing arr[5] causes
            an ArrayIndexOutOfBoundsException.

            Therefore, we use:

            i < arr.length
        */


        int[] rollNumbers = {12, 13, 14, 15, 16};

        System.out.println("\nArray Traversal using For Loop:");

        for (int i = 0; i < rollNumbers.length; i++) {

            System.out.println(
                    "Index: " + i +
                            " | Element: " + rollNumbers[i]
            );

        }


        // =========================================================================
        // 12. ENHANCED FOR LOOP (FOR-EACH LOOP)
        // =========================================================================

        /*
            Java provides another way to traverse arrays.

            It is called the ENHANCED FOR LOOP or FOR-EACH LOOP.

            SYNTAX:

            for(datatype variable : arrayName) {

                // statements

            }

            Example:

            for(int element : rollNumbers) {

                System.out.println(element);

            }


            HOW DOES IT WORK?

            - Java automatically visits each element.
            - The current element is assigned to the loop variable.
            - We do not need to manually manage the index.


            DIFFERENCE BETWEEN NORMAL FOR LOOP AND ENHANCED FOR LOOP:

            NORMAL FOR LOOP:

            - Provides direct access to indexes.
            - Useful when modifying elements using indexes.
            - Useful when traversing a specific range.
            - Gives greater control over traversal.


            ENHANCED FOR LOOP:

            - Provides direct access to elements.
            - Cleaner syntax for simple traversal.
            - Does not directly provide the current index.

            IMPORTANT:

            Assigning a different value to the enhanced for loop
            variable does not modify the original array element.

            Example:

            for(int element : rollNumbers) {

                element = 100;

            }

            This does not change the values inside rollNumbers.
        */


        System.out.println("\nArray Traversal using Enhanced For Loop:");

        for (int element : rollNumbers) {

            System.out.println(element);

        }


        // =========================================================================
        // 13. DEFAULT VALUES IN ARRAYS
        // =========================================================================

        /*
            When an array object is created using the new keyword,
            Java automatically initializes its elements with default values.

            DEFAULT VALUES:

            byte       -> 0
            short      -> 0
            int        -> 0
            long       -> 0L
            float      -> 0.0f
            double     -> 0.0d
            char       -> '\u0000'
            boolean    -> false
            References -> null

            Example:

            int[] arr = new int[5];

            Result:

            [0, 0, 0, 0, 0]

            boolean[] arr = new boolean[3];

            Result:

            [false, false, false]

            IMPORTANT:

            Default initialization applies to array elements.

            Local variables declared inside methods do not
            automatically receive default values.
        */


        int[] defaultArray = new int[5];

        System.out.println("\nDefault integer array:");

        for (int element : defaultArray) {

            System.out.println(element);

        }


        // =========================================================================
        // 14. IMPORTANT OBSERVATIONS
        // =========================================================================

        /*
            1. Arrays are fixed-size data structures.

            2. Arrays store elements of the same component type.

            3. Array indexing starts from zero.

            4. The last valid index is array.length - 1.

            5. Arrays are objects in Java.

            6. Array elements can be accessed using indexes.

            7. Array elements can be modified after creation.

            8. Array length cannot be changed after creation.

            9. Use .length to obtain the total number of elements.

            10. Use normal for loops when indexes are required.

            11. Use enhanced for loops for simple traversal.

            12. Java automatically assigns default values to array elements.

            13. Accessing an invalid index causes
                ArrayIndexOutOfBoundsException.

            14. An array reference can refer to null if no array
                object has been assigned to it.


            FINAL UNDERSTANDING:

            Arrays provide a structured way of storing and managing
            multiple values of the same component type.

            They are fundamental to programming and form the basis
            for understanding many other data structures and algorithms.

        */


        System.out.println("\n======================================");

        System.out.println("JAVA ARRAY BASICS COMPLETED!");

        System.out.println("======================================");


    }

}

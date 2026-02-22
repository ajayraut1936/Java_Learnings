package org.example.Java_Self_Learning.Phase1;

/**
 * DataTypesDemo - Understanding all Java Data Types
 *
 * Java Data Types
 *
 * ---------------------------------
 * Java has 8 primitive data types and several non-primitive (reference) data types.
 * Java is a statically typed language, meaning every variable must have a declared type.
 * Data types define the kind of values a variable can hold and how much memory it requires.
 *
 * There are two main categories:
 * 1. Primitive Data Types
 * 2. Non-Primitive (Reference) Data Types
 *
 * ---------------------------------
 * 1. Primitive Data Types (8 types)
 * ---------------------------------
 * * byte    - 8-bit signed integer
 *   // Range: -128 to 127
 *   // Example: byte b = 10;
 *
 * * short   - 16-bit signed integer // signed means it can hold both positive and negative values
 *   // Range: -32,768 to 32,767
 *   // Example: short s = 1000;
 *
 * * int     - 32-bit signed integer
 *   // Range: -2,147,483,648 to 2,147,483,647
 *   // Example: int i = 50000;
 *
 * * long    - 64-bit signed integer
 *   // Range: -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
 *   // Example: long l = 100000L;
 *
 * * float   - 32-bit floating point
 *   // Approximate range: 3.4e−038 to 3.4e+038
 *   // Example: float f = 5.75f;
 *
 * * double  - 64-bit floating point
 *   // Approximate range: 1.7e−308 to 1.7e+308
 *   // Example: double d = 19.99;
 *
 * * char    - 16-bit Unicode character
 *   // Range: '\u0000' (0) to '\uffff' (65,535)
 *   // Example: char c = 'A';
 *
 * * boolean - Logical values
 *   // Only two possible values: true or false
 *   // Example: boolean flag = true;
 *
 * ---------------------------------
 * 2. Non-Primitive (Reference) Data Types
 * ---------------------------------
 * * String
 *   // Represents a sequence of characters
 *   // Example: String str = "Hello";
 *
 * * Arrays
 *   // Collection of elements of the same type
 *   // Example: int[] arr = {1, 2, 3};
 *
 * * Classes
 *   // User-defined types that can contain fields and methods
 *   // Example: class Person { String name; int age; }
 *
 * * Interfaces
 *   // Abstract types that define contracts for classes
 *   // Example: interface Animal { void sound(); }
 *
 * ---------------------------------
 * Special Notes:
 * ---------------------------------
 * * Primitive types are predefined by Java and stored directly in memory.
 * * Non-primitive types store references (addresses) to objects in memory.
 * * Default values:
 *   - int, short, byte, long → 0
 *   - float, double → 0.0
 *   - char → '\u0000'
 *   - boolean → false
 *   - Objects (non-primitive) → null
 *
 *
 * Java has 8 primitive data types:
 * 1. byte (8-bit) - Range: -128 to 127
 * 2. short (16-bit) - Range: -32,768 to 32,767
 * 3. int (32-bit) - Range: -2,147,483,648 to 2,147,483,647
 * 4. long (64-bit) - Range: -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
 * 5. float (32-bit) - Single precision floating point
 * 6. double (64-bit) - Double precision floating point (default for decimals)
 * 7. boolean - true or false
 * 8. char (16-bit) - Single character (Unicode)
 *
 * Reference types: Classes, Arrays, Interfaces
 */
public class DataTypesDemo {
    public static void main(String[] args) {
        // ===== PRIMITIVE DATA TYPES =====

        // 1. BYTE - Small integer values
        System.out.println("===== BYTE DATA TYPE =====");
        byte age = 25;  // Range: -128 to 127
        byte maxByte = Byte.MAX_VALUE;  // 127
        byte minByte = Byte.MIN_VALUE;  // -128
        System.out.println("Age (byte): " + age);
        System.out.println("Max byte value: " + maxByte);
        System.out.println("Min byte value: " + minByte);

        // 2. SHORT - Larger integers than byte
        System.out.println("\n===== SHORT DATA TYPE =====");
        short salary = 10000;  // Range: -32,768 to 32,767
        short maxShort = Short.MAX_VALUE;
        short minShort = Short.MIN_VALUE;
        System.out.println("Salary (short): " + salary);
        System.out.println("Max short value: " + maxShort);
        System.out.println("Min short value: " + minShort);

        // 3. INT - Most common integer type
        System.out.println("\n===== INT DATA TYPE =====");
        int population = 1000000;  // Default integer type
        int maxInt = Integer.MAX_VALUE;
        int minInt = Integer.MIN_VALUE;
        System.out.println("Population (int): " + population);
        System.out.println("Max int value: " + maxInt);
        System.out.println("Min int value: " + minInt);

        // 4. LONG - For very large integers
        System.out.println("\n===== LONG DATA TYPE =====");
        long distance = 1000000000000L;  // Must use 'L' suffix for long literals
        long maxLong = Long.MAX_VALUE;
        long minLong = Long.MIN_VALUE;
        System.out.println("Distance (long): " + distance);
        System.out.println("Max long value: " + maxLong);
        System.out.println("Min long value: " + minLong);

        // 5. FLOAT - Single precision decimals
        System.out.println("\n===== FLOAT DATA TYPE =====");
        float pi = 3.14159f;  // Must use 'f' suffix for float literals
        float maxFloat = Float.MAX_VALUE;
        float minFloat = Float.MIN_VALUE;
        System.out.println("Pi (float): " + pi);
        System.out.println("Max float value: " + maxFloat);
        System.out.println("Min float value: " + minFloat);

        // 6. DOUBLE - Double precision decimals (preferred for decimals)
        System.out.println("\n===== DOUBLE DATA TYPE =====");
        double price = 99.99;  // Default type for decimal numbers
        double maxDouble = Double.MAX_VALUE;
        double minDouble = Double.MIN_VALUE;
        System.out.println("Price (double): " + price);
        System.out.println("Max double value: " + maxDouble);
        System.out.println("Min double value: " + minDouble);

        // 7. BOOLEAN - True or False
        System.out.println("\n===== BOOLEAN DATA TYPE =====");
        boolean isActive = true;
        boolean isDeleted = false;
        System.out.println("Is Active (boolean): " + isActive);
        System.out.println("Is Deleted (boolean): " + isDeleted);

        // 8. CHAR - Single character (Unicode)
        System.out.println("\n===== CHAR DATA TYPE =====");
        char grade = 'A';
        char unicode = '\u0041';  // Unicode representation of 'A'
        System.out.println("Grade (char): " + grade);
        System.out.println("Unicode char: " + unicode);
        System.out.println("Character value: " + (int)grade);  // ASCII value: 65

        // ===== TYPE CASTING =====
        System.out.println("\n===== TYPE CASTING =====");

        // Implicit Casting (Automatic - smaller to larger)
        System.out.println("\nImplicit Casting (smaller to larger):");
        int intValue = 100;
        long longValue = intValue;  // int -> long (automatic)
        double doubleValue = intValue;  // int -> double (automatic)
        System.out.println("int to long: " + longValue);
        System.out.println("int to double: " + doubleValue);

        // Explicit Casting (Manual - larger to smaller)
        System.out.println("\nExplicit Casting (larger to smaller):");
        double doubleNum = 123.45;
        int castToInt = (int) doubleNum;  // double -> int (explicit, loses decimal)
        System.out.println("double to int: " + castToInt);  // Output: 123

        // String to Number conversion
        System.out.println("\nString to Number Conversion:");
        String numString = "42";
        int convertedInt = Integer.parseInt(numString);  // String to int
        double convertedDouble = Double.parseDouble("3.14");  // String to double
        System.out.println("String to int: " + convertedInt);
        System.out.println("String to double: " + convertedDouble);

        // Number to String conversion
        System.out.println("\nNumber to String Conversion:");
        int num = 99;
        String fromInt = String.valueOf(num);  // int to String
        String fromDouble = String.valueOf(3.14);
        System.out.println("int to String: " + fromInt);
        System.out.println("double to String: " + fromDouble);

        // ===== DEFAULT VALUES =====
        System.out.println("\n===== DEFAULT VALUES IN CLASSES =====");
        DefaultValuesExample example = new DefaultValuesExample();
        System.out.println("Default byte: " + example.byteVar);
        System.out.println("Default int: " + example.intVar);
        System.out.println("Default long: " + example.longVar);
        System.out.println("Default float: " + example.floatVar);
        System.out.println("Default double: " + example.doubleVar);
        System.out.println("Default boolean: " + example.booleanVar);
        System.out.println("Default char: '" + example.charVar + "'");
        System.out.println("Default String (reference): " + example.stringVar);
    }
}

// Helper class to show default values
class DefaultValuesExample {
    public byte byteVar;      // Default: 0
    public short shortVar;    // Default: 0
    public int intVar;        // Default: 0
    public long longVar;      // Default: 0L
    public float floatVar;    // Default: 0.0f
    public double doubleVar;  // Default: 0.0d
    public boolean booleanVar; // Default: false
    public char charVar;      // Default: '\u0000'
    public String stringVar;  // Default: null
}

/*
 * EXPECTED OUTPUT:
 *
 * ===== BYTE DATA TYPE =====
 * Age (byte): 25
 * Max byte value: 127
 * Min byte value: -128
 *
 * ===== SHORT DATA TYPE =====
 * Salary (short): 10000
 * Max short value: 32767
 * Min short value: -32768
 *
 * ===== INT DATA TYPE =====
 * Population (int): 1000000
 * Max int value: 2147483647
 * Min int value: -2147483648
 *
 * ===== LONG DATA TYPE =====
 * Distance (long): 1000000000000
 * Max long value: 9223372036854775807
 * Min long value: -9223372036854775808
 *
 * ===== FLOAT DATA TYPE =====
 * Pi (float): 3.14159
 * Max float value: 3.4028235E38
 * Min float value: 1.4E-45
 *
 * ===== DOUBLE DATA TYPE =====
 * Price (double): 99.99
 * Max double value: 1.7976931348623157E308
 * Min double value: 4.9E-324
 *
 * ===== BOOLEAN DATA TYPE =====
 * Is Active (boolean): true
 * Is Deleted (boolean): false
 *
 * ===== CHAR DATA TYPE =====
 * Grade (char): A
 * Unicode char: A
 * Character value: 65
 *
 * ===== TYPE CASTING =====
 *
 * Implicit Casting (smaller to larger):
 * int to long: 100
 * int to double: 100.0
 *
 * Explicit Casting (larger to smaller):
 * double to int: 123
 *
 * String to Number Conversion:
 * String to int: 42
 * String to double: 3.14
 *
 * Number to String Conversion:
 * int to String: 99
 * double to String: 3.14
 *
 * ===== DEFAULT VALUES IN CLASSES =====
 * Default byte: 0
 * Default int: 0
 * Default long: 0
 * Default float: 0.0
 * Default double: 0.0
 * Default boolean: false
 * Default char: ''
 * Default String (reference): null
 */


package Lessons.StringClass;

/*

String class:

-it is a unique class
-it belongs to java.lang package
-it contains string literals
-The only class that contains literals
-it has static and instance methods

-in many languages, strings are fundamental date types inherent to the language
-in Java, Strings are handled with classes
    -String class (String objects hold text strings that you can't change)
    -StringBuffer class (Use this class if you want to change the actual text in the string)

-The String class is enormously powerful

-Methods & Constructors of String class are used for string processing
    -Converting string to a character array
    -Converting numbers into strings
    -Searching strings
    -Creating substrings
    -Changing the class of the string
    -Getting a string's length
    -Compare strings
    -Joining strings
    -Much more

-Declaring a String object:
    -String message = "Welcome to Java!";
        Contains string literal and does not call string constructor
    -String message = new String ("welcome to Java!");
        Creates string object containing string literals
    -String s = new String();
        Creates empty string object

-String Comparisons
-String Concatenation
-Substrings
-String Length
-Retrieving Individual Characters in a String

- any character you put into double quote becomes a string constant
- non static methods invoked using object
- static methods are invoked by using className.methodName

- String class is immutable(String objects hold text strings that you can't change)
- StringBuffer is mutable, can be changed

Lecture - String

Important classes for String Processing from the API
    1. String from java.lang package
    2. StringBuilder from java.lang package
    3. StringBuffer from java.lang package
    4. StringTokenizer from java.util package
    5. StreamTokenizer from java.io. package

The String class is an immutable class whereas StringBuffer and StringBuilder classes are mutable.
...StringBuffer is synchronized i.e. thread safe. It means two threads

 */
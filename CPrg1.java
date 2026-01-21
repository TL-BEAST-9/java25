//package declaration (Optional)
package mypkg;

//import Statement(Optional)
import java.util.*;

/* This line declares a public class named Prg1. The 'public' access modifier means that the class can be accessed from anywhere. 
The 'class' keyword is used to define a class in Java.*/
public class Prg1
{
    /*This line declares the main method, which is the entry point of the program. 
    The 'public' access modifier means that the method can be accessed from anywhere. 
    The 'static' keyword means that the method can be called without creating an instance of the class. 
    The 'void' keyword means that the method does not return any value. 
    The 'main' method is the entry point of the program. 
    The 'String[] arg' parameter is an array of strings that represents the command line arguments passed to the program.*/
    public static void main(String[] arg)
    { 
        /* This line prints the string "welcome to java programming" to the console. 
        'System.out.println' is a method that prints its argument to the console, followed by a newline character. 
        The string "welcome to java programming" is the argument passed to the method.*/
        System.out.println("Welcome to JAVA Programming.");
    }
}
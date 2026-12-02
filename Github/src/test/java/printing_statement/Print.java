package printing_statement;

public class Print {
	 public static void main(String[] args) {
	        // Print with a new line
	        System.out.println("Hello, World!");

	        // Print without a new line
	        System.out.print("Hello, ");
	        System.out.print("Java!");
	        System.out.println();

	        // Print variables
	        String name = "Vijay";
	        int age = 20;
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);

	        // Formatted output
	        System.out.printf("%s is %d years old.%n", name, age);
	    }
	}



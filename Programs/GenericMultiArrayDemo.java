class Student {
    String name;
    int marks[];

    // Constructor to initialize name and marks array
    Student(String name, int[] m) {
        this.name = name;
        marks = m;
    }

    void printStudent() {
        System.out.println("Student NAME IS : " + name);
        System.out.println("Marks : " + marks[0] + " " + marks[1]);
    }
}

// A simple utility class to demonstrate array reversal, as generics cannot directly handle primitive array types like int[]
class ArrayUtil {
    // Generic method to reverse an array of any reference type (like String or Student)
    public static <E> void reverseArray(E[] arr) {
        int front = 0;
        int rear = arr.length - 1;
        while (front < rear) {
            E temp = arr[front];
            arr[front] = arr[rear];
            arr[rear] = temp;
            front++;
            rear--;
        }
    }

    // Overloaded method to print a String array
    public static void printArray(String[] arr) {
        System.out.print("String Array: ");
        for (String s : arr) {
            System.out.print(s + " ");
        }
        System.out.println();
    }

    // Overloaded method to print a Student array
    public static void printArray(Student[] arr) {
        System.out.println("Student Array Contents:");
        for (Student s : arr) {
            s.printStudent();
        }
    }
}

class GenericMultiArrayDemo {
    public static void main(String args[]) {
        String t[] = {"A", "B", "C"};
        
        // Correct initialization of a Student array
        Student s[] = new Student[2];
        s[0] = new Student("Ram", new int[]{98, 99});
        s[1] = new Student("Raman", new int[]{88, 89});

        System.out.println("--- Initial Data ---");
        ArrayUtil.printArray(t);
        ArrayUtil.printArray(s);

        System.out.println("\n--- Reversing String Array ---");
        ArrayUtil.reverseArray(t);
        ArrayUtil.printArray(t); // Should now be ["C", "B", "A"]

        System.out.println("\n--- Reversing Student Array ---");
        ArrayUtil.reverseArray(s);
        ArrayUtil.printArray(s); // Order of students is swapped
    }
}

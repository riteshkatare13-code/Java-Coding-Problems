class GenericBound<T extends java.lang.Number> {
    T array[];

    GenericBound(T[] t) {
        array = t;
    }

    double average() {
        double sum = 0.0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i].doubleValue();
        }
        return sum / array.length;
    }
}

class GenericBoundDemo {
    public static void main(String args[]) {
        Integer arrInt[] = {1, 2, 3, 4, 5};
        GenericBound<Integer> aobj = new GenericBound<Integer>(arrInt);
        double avgInt = aobj.average();
        System.out.println("Average is (for int data) : " + avgInt);

        Double arrdouble[] = {1.1, 2.1, 3.1, 4.1, 5.1};
        GenericBound<Double> bobj = new GenericBound<Double>(arrdouble);
        double avgDouble = bobj.average();
        System.out.println("Average is (for double data) : " + avgDouble);

        String arrStr[] = {"A", "B", "C", "D"};
        
        // The following lines remain commented out because they will cause a
        // compile-time error due to String not extending Number:
		try{
			GenericBound<String> cobj = new GenericBound<String>(arrStr);
            double avgString = cobj.average();
		    System.out.println("Average is : " + avgString);
		}catch(Exception e){
			System.out.println("Error Detected");
		}

    } // Missing brace for main method
} // Missing brace for GenericBoundDemo class

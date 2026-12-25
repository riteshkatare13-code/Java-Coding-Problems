class A {
    int i;
    protected int j;

    void setij(int x, int y) {
        i = x;
        j = y; // Corrected: assign y to j
    }
}

class B extends A {
    int total;

    void sum() {
        total = i + j;
    }
}

class Demostration_714 { // Corrected spelling: Demonstration
    public static void main(String args[]) {
        B in = new B();
        in.setij(12, 24);
        in.sum(); 
        System.out.println("i=" + in.i + ", j=" + in.j + ", total=" + in.total);
    }
}
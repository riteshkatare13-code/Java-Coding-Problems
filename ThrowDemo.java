class ThrowDemo {
    static void demoProc() {
        try {
            throw new InterruptedException("An Interrupt occurred");
        } catch (InterruptedException e) {
            System.out.println("Exception is caught in demoProc()");
            throw e; // rethrowing exception
        }
    }

    public static void main(String args[]) {
        try {
            demoProc();
        } catch (Exception e) {
            System.out.println("Exception thrown by demoProc() is caught here");
        }
    }
}

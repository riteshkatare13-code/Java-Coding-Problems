class CommandLineInput {
    public static void main(String args[]) {
        int number, InvalidCount = 0, ValidCount = 0;

        for (int i = 0; i < args.length; i++) {
            try {
                number = Integer.parseInt(args[i]); // ✅ Corrected ParseInt → parseInt
                ValidCount++;
                System.out.println("Valid Number at index " + i + " : " + args[i]);
            } catch (NumberFormatException e) {
                InvalidCount++;
                System.out.println("Invalid Number at index " + i + " : " + args[i]);
            }
        }

        System.out.println("Invalid Entries: " + InvalidCount);
        System.out.println("Valid Entries: " + ValidCount);
    }
}

		
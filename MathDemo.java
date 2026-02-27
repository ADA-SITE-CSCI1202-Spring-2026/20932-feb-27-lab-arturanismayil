class MathDemo {

    // a. returns the smaller number
    int min(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }

    // b. returns the bigger number
    int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    // c. returns the sum of all elements in array
    int sum(int[] args) {
        int total = 0;
        for (int i = 0; i < args.length; i++) {
            total = total + args[i];
        }
        return total;
    }

    // d. returns the average of array elements
    float mean(int[] args) {
        int total = sum(args);   // calling sum method
        float average = (float) total / args.length;
        return average;
    }

    // e. returns factorial of a number
    int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {

        MathDemo obj = new MathDemo();  // creating object

        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Minimum: " + obj.min(10, 5));
        System.out.println("Maximum: " + obj.max(10, 5));
        System.out.println("Sum: " + obj.sum(numbers));
        System.out.println("Mean: " + obj.mean(numbers));
        System.out.println("Factorial of 5: " + obj.factorial(5));
    }
}

/*
f. Advantage of defining these methods as static:

When methods are static, they belong to the class, not to an object.
So we don’t need to create an object to use them.
*/
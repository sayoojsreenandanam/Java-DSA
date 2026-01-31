// here the program concatenates same array twice to from the big array

import java.util.Arrays;

class arrayconcat {
    public int[] getConcatenation(int[] nums) {

        // find the legght of the array
        int n = nums.length;

        // create a new array
        int[] ans = new int[2 * n];

        // function to copy array to a newly created array
        System.arraycopy(nums, 0, ans, 0, n);
        // (src array,start index of src ,destination array ,start pos dest,total number
        // of elements)
        System.arraycopy(nums, 0, ans, n, n);
        return ans;
    }

    public static void main(String[] args) {
        // 1. Create an instance of the class
        arrayconcat solution = new arrayconcat();

        // 2. Define a test array
        int[] input = { 1, 2, 1 };

        // 3. Call the method and store the result
        int[] result = solution.getConcatenation(input);

        // 4. Print the output using Arrays.toString()
        System.out.println("Original: " + Arrays.toString(input));
        System.out.println("Concatenated: " + Arrays.toString(result));
    }
}

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {7,69,48,33,64,23};

        int largest = arr[0];
        int secondLargest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        if (largest == secondLargest) {
            System.out.println("No second largest element.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }
    }
}
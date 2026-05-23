import java.util.Arrays;

public class ArrayStuff {
  public static void main(String[] args){
    int[] arr = generateArray(10, 0, 9);
    //System.out.println(arr);
    System.out.println(Arrays.toString(arr));

    int indexOfTwo, indexOfSeven;

    indexOfTwo = linearSearch(arr, 2);
    System.out.println("Index of 2: " + indexOfTwo);
    indexOfSeven = linearSearch(arr, 7);
    System.out.println("Index of 7: " + indexOfSeven);

    Arrays.sort(arr);
    System.out.println(Arrays.toString(arr));

    indexOfTwo = binarySearch(arr, 2);
    System.out.println("Index of 2: " + indexOfTwo);
    indexOfSeven = binarySearch(arr, 7);
    System.out.println("Index of 7: " + indexOfSeven);

  }

  public static int binarySearch(int[] arr, int key){
    int lo = 0;
    int hi = arr.length - 1;

    while(hi > lo) {
      int mid = (lo + hi) / 2;
      if(key < arr[mid]) {
        hi = mid - 1;
      }
      else if(key > arr[mid]) {
        lo = mid + 1;
      }
      else{
        return mid;
      }
    }
      return -1;
  }

  public static int linearSearch(int[] arr, int key) {
    for(int i = 0; i < arr.length; i++) {
      if(key == arr[i]) {
        return i;
      }
    }
    return -1;
  }

  public static int[] generateArray(int maxLength, int minValue, int maxValue) {


    int[] array = new int[(int)(Math.random() * (maxLength + 1))];

    for(int i = 0; i < array.length; i++) {
      array[i] = (int)(minValue + Math.random() * (maxValue - minValue + 1));
  }
    return array;
  }
}

public class test {
    public static void countEvens(int[] arr) {
    int count = 0;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] % 2 == 0) {
            count++;
        }
        else {
            continue;
        }
    }
    System.out.println(count);

    }

    public static void main(String[] args) {
        
    }
}
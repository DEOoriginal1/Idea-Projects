import org.w3c.dom.ls.LSOutput;

public class CountingNumbers {
    public static void main(String... args) {
//    private int number;
        int[] numbers = {1, 2, 3, 5, 6, 7,8,9,10};

        System.out.print(counting(numbers));
    }
//    public CountingNumbers() {
//        numbers = new int[number];
//    }
//
//    public boolean isEmpty(){
//        return number == 0;
//    }

    public static int counting(int[] numbers){
        int counter = 0;
        for(int index = 0; index < numbers.length; index++){
            for(int count = index + 1; count < numbers.length; count++){
                if(numbers[index] + 1 == numbers[count])
                    counter++;
            }
        }
                return counter;
    }

}

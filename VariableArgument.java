public class VariableArgument {
    public static void main(String[] args) {
        System.out.println(sum(1, 2, 3, 4, 5));
    }

    static int sum(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }
}

public class SwitchStatement {
    public static void main(String[] args) {
        String grade = "A";
        // Ini adalah contoh switch statement menggunakan lambda expression
        switch (grade) {
            case "A" -> System.out.println("Excellent");
            case "B", "C" -> System.out.println("Well done");
            case "D" -> System.out.println("You passed");
            case "E" -> System.out.println("Better try again");
            default -> {
                System.out.println("Invalid grade");
            }
        }

        // Contoh switch statement dengan yield
        String yieldResult = switch (grade) {
            case "A":
                yield "Nilai kamu sempurna";
            case "B", "C":
                yield "Nilai kamu bagus";
            case "D":
                yield "Nilai kamu cukup";
            case "E":
                yield "Nilai kamu kurang";
            default:
                yield "Nilai tidak valid";
        };
        System.out.println(yieldResult);
    }
}

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {

    static void main() {
        MathOperation add = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }

        };
        System.out.println("Addition: 4 + 7 = " + add.operate(4, 7));

        StringManipulator stringManipulator = str -> str.toUpperCase();
        String input = "CoUnT UpPerCasE";
        System.out.println(input + " -> " + stringManipulator.manipulate(input));

        Function<String, Integer> counter = StringListProcessor::countUppercase;
        System.out.println("Number of Uppercase: " + counter.apply(input));

        Supplier<Integer> randomSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);
        System.out.println("Випадкове число: " + randomSupplier.get());
    }
}

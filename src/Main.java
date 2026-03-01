//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Integer variables
        int intOperandA = 15;
        int intOperandB = 4;
        int intSum, intProduct, intDifference, intQuotient, intModulo;

        intSum = intOperandA + intOperandB;
        intProduct = intOperandA * intOperandB;
        intDifference = intOperandA - intOperandB;
        intQuotient = intOperandA / intOperandB;
        intModulo = intOperandA % intOperandB;

        System.out.println("Int Sum: " + intOperandA + " + " + intOperandB + " = " + intSum);
        System.out.println("Int Product: " + intOperandA + " * " + intOperandB + " = " + intProduct);
        System.out.println("Int Difference: " + intOperandA + " - " + intOperandB + " = " + intDifference);
        System.out.println("Int Quotient: " + intOperandA + " / " + intOperandB + " = " + intQuotient);
        System.out.println("Int Modulo: " + intOperandA + " % " + intOperandB + " = " + intModulo);

        // Double variables
        double doubleOperandA = 15.5;
        double doubleOperandB = 4.2;
        double doubleSum, doubleProduct, doubleDifference, doubleQuotient;

        doubleSum = doubleOperandA + doubleOperandB;
        doubleProduct = doubleOperandA * doubleOperandB;
        doubleDifference = doubleOperandA - doubleOperandB;
        doubleQuotient = doubleOperandA / doubleOperandB;

        System.out.println("\nDouble Sum: " + doubleSum);
        System.out.println("Double Product: " + doubleProduct);
        System.out.println("Double Difference: " + doubleDifference);
        System.out.println("Double Quotient: " + doubleQuotient);

        // Meaningful variables
        int numberOfKids = 2;
        boolean isRaining = false;
        double gasPrice = 3.45;
        int favoriteNumber = 23;
        int shoeSize = 10;
        int birthMonth = 5;
        String fullName = "Ammar Salem";

        System.out.println("\nMy name is " + fullName);
        System.out.println("Favorite number: " + favoriteNumber);
    }
}
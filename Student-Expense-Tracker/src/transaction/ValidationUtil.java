package transaction;

public class ValidationUtil {

    // Check whether description is empty
    public static boolean isDescriptionValid(String description) {
        return description != null && !description.trim().isEmpty();
    }

    // Check whether amount is valid
    public static boolean isAmountValid(String amount) {

        try {
            double value = Double.parseDouble(amount);

            return value > 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Check whether date is empty
    public static boolean isDateValid(String date) {
        return date != null && !date.trim().isEmpty();
    }

    // Check all transaction inputs
    public static boolean isTransactionValid(
            String description, String amount, String date) {

        return isDescriptionValid(description)
                && isAmountValid(amount)
                && isDateValid(date);
    }
}

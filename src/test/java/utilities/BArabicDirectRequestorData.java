package utilities;

public class BArabicDirectRequestorData {
    private static String generatedMobileNumber;

    public static void setGeneratedMobileNumber(String mobileNumber) {
        generatedMobileNumber = mobileNumber;
    }

    public static String getGeneratedMobileNumber() {
        return generatedMobileNumber;
    }
}

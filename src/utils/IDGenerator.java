package utils;
public class IDGenerator {
    private static int memberCounter = 1;
    private static int trainerCounter = 1;
    private static int planCounter = 1;
    private static int membershipCounter = 1;
    private static int paymentCounter = 1;
    private static int attendanceCounter = 1;
    public static String generateMemberId() {
        return "MEM" + String.format("%03d", memberCounter++);
    }

    public static String generateTrainerId() {
        return "TRN" + String.format("%03d", trainerCounter++);
    }

    public static String generatePlanId() {
        return "PLN" + String.format("%03d", planCounter++);
    }

    public static String generateMembershipId() {
        return "MS" + String.format("%03d", membershipCounter++);
    }

    public static String generatePaymentId() {
        return "PAY" + String.format("%03d", paymentCounter++);
    }

    public static String generateAttendanceId() {
        return "ATT" + String.format("%03d", attendanceCounter++);
    }
}

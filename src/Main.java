import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // ===================== Задача 1 =====================
        checkLeapYear(2021);
        checkLeapYear(2024);
        checkLeapYear(1900);

        System.out.println();

        // ===================== Задача 2 =====================
        suggestAppVersion(0, 2013); // iOS, старый телефон
        suggestAppVersion(1, 2018); // Android, новый телефон

        System.out.println();

        // ===================== Задача 3 =====================
        int deliveryDistance = 95;
        int days = calculateDeliveryDays(deliveryDistance);
        System.out.println("Потребуется дней: " + days);
    }

    // ===================== Метод для задачи 1 =====================

    public static void checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    // ===================== Метод для задачи 2 =====================

    public static void suggestAppVersion(int osType, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();

        String osName;
        if (osType == 0) {
            osName = "iOS";
        } else {
            osName = "Android";
        }

        String versionType;
        if (clientDeviceYear < currentYear) {
            versionType = "облегченную версию";
        } else {
            versionType = "версию";
        }

        System.out.println("Установите " + versionType + " приложения для " + osName + " по ссылке");
    }

    // ===================== Метод для задачи 3 =====================

    public static int calculateDeliveryDays(int distance) {
        if (distance <= 20) {
            return 1;
        } else if (distance <= 60) {
            return 2;
        } else if (distance <= 100) {
            return 3;
        } else {
            return -1; // доставки нет
        }
    }
}
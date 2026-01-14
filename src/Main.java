import java.time.LocalDate;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Ex1
        System.out.println("\n\rEx1\n\r");
        checkLeapYear(new Random().nextInt(1000, 3000));
        //Ex2
        System.out.println("\n\rEx2\n\r");
        choseVersion(new Random().nextInt(0, 2), new Random().nextInt(2015, 2026));
        //Ex3
        System.out.println("\n\rEx3\n\r");
        System.out.println(calculateDeliveryDays(new Random().nextInt(0, 110)));

    }

    //Ex1 method
    public static void checkLeapYear(int year) {
        if ((((year - 1584) % 4 == 0 || (year - 1584) % 400 == 0) && ((year - 1584) % 100 != 0) && year > 1584)) {
            System.out.println(String.format("%d год - високосный год", year));
        } else {
            System.out.println(String.format("%d год - не високосный год", year));
        }
    }

    //Ex2 method
    public static void choseVersion(int clientOS, int clientDeviceYear) {
        if (clientOS == 0 && clientDeviceYear >= LocalDate.now().getYear()) {
            System.out.println("Установите версию приложения для iOS по ссылке ");
        } else if (clientOS == 1 && clientDeviceYear >= LocalDate.now().getYear()) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear < LocalDate.now().getYear()) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < LocalDate.now().getYear()) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Не верные входные данные");
        }
    }

    //Ex3 method
    public static int calculateDeliveryDays(int deliveryDistance) {
        int daysForDelivery = 0;
        System.out.println("\n\rEx4\n\r");
        if (deliveryDistance < 20 && deliveryDistance > 0) {
            System.out.println(String.format("Потребуется дней: %d", daysForDelivery + 1));
            daysForDelivery += 1;
        } else if (deliveryDistance < 60) {
            System.out.println(String.format("Потребуется дней: %d", daysForDelivery + 2));
            daysForDelivery += 2;
        } else if (deliveryDistance < 100) {
            System.out.println(String.format("Потребуется дней: %d", daysForDelivery + 3));
            daysForDelivery += 3;
        } else if (deliveryDistance >= 100) {
            System.out.println("Свыше 100 км доставки нет");
        } else {
            System.out.println("Не верные входные данные");
        }
        return daysForDelivery;
    }
}



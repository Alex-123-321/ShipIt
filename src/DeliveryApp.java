import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(30);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(20);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    reportStatuses();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Изменить местоположение посылки (выберите новую локацию)");
        System.out.println("5 — Показать содержимое выбранной коробки");
        System.out.println("0 — Завершить");
    }


    private static void addParcel() {
        System.out.println("Выберите тип посылки");
        System.out.println("1 — стандартная");
        System.out.println("2 — хрупкая");
        System.out.println("3 — скоропортящаяся");
        int number = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Введите вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        if (number == 1) {
            StandardParcel parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            allParcels.add(parcel);
            standardBox.addParcel(parcel);
        } else if (number == 2) {
            FragileParcel parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
            allParcels.add(parcel);
            trackableParcels.add(parcel);
            fragileBox.addParcel(parcel);
        } else {
            System.out.println("Введите срок хранения посылки:");
            int timeToLive = Integer.parseInt(scanner.nextLine());
            PerishableParcel parcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            allParcels.add(parcel);
            perishableBox.addParcel(parcel);
        }

    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
            }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех доставок составляет " + totalCost);
    }

    private static void reportStatuses() {
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();
        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        System.out.println("Выберите тип посылки");
        System.out.println("1 — стандартная");
        System.out.println("2 — хрупкая");
        System.out.println("3 — скоропортящаяся");
        int boxType = Integer.parseInt(scanner.nextLine());

        if (boxType == 1) {
            for (StandardParcel parcel : standardBox.getAllParcels()) {
                System.out.println(parcel.getDescription());
            }
        } else if (boxType == 2) {
            for (FragileParcel parcel : fragileBox.getAllParcels()) {
                System.out.println(parcel.getDescription());
            }
        } else if (boxType == 3) {
            for (PerishableParcel parcel : perishableBox.getAllParcels()) {
                System.out.println(parcel.getDescription());
            }
        } else {
            System.out.println("Неверный выбор.");
        }
    }

}

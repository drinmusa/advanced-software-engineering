
public class Main {

    public static void main(String[] args) {

        Course course = new Course("Java Advanced", 10000, 1);

        PriceService priceService = new PriceService();
        NotificationService notificationService =
            new NotificationService();

        ReservationService service = new ReservationService(
            course,
            priceService,
            notificationService
        );

        System.out.println("Ana " +
            service.reserve(new Student("Ana", "STUDENT")));

        System.out.println("Ben " +
            service.reserve(new Student("Ben", "STANDARD")));

        System.out.println(notificationService.messages.get(0));

        System.out.println("Pagesat në centë " + service.charges);
        System.out.println("Vende të lira " + course.seats);
    }
}

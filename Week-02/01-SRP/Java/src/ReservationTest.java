
import java.util.List;

public class ReservationTest {

    static void check(boolean ok, String field) {
        if (!ok) {
            throw new AssertionError("FAILED: " + field);
        }
        System.out.println("PASSED: " + field);
    }

    public static void main(String[] args) {

        Course course = new Course("Java Advanced", 10000, 1);

        PriceService priceService = new PriceService();
        NotificationService notificationService = new NotificationService();

        ReservationService service = new ReservationService(
            course,
            priceService,
            notificationService
        );

        check(
            service.reserve(new Student("Ana", "STUDENT")).equals("CONFIRMED"),
            "Ana reservation"
        );

        check(course.seats == 0, "Course capacity");

        check(
            service.reserve(new Student("Ben", "STANDARD")).equals("FULL"),
            "Reject reservation when full"
        );

        check(service.rows.size() == 1, "Only one reservation recorded");

        Reservation r = service.rows.get(0);

        check(
            r.student.equals("Ana") &&
            r.course.equals(course.title) &&
            r.cents == 9000,
            "Reservation details"
        );

        check(
            service.charges.equals(List.of(9000)),
            "Student discount calculation"
        );

        check(
            notificationService.messages.equals(
                List.of("Ana, Java Advanced u konfirmua për 90,00 €")
            ),
            "Confirmation notification"
        );

        System.out.println("\nALL TESTS PASSED!");
    }
}


import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private final Course course;
    private final PriceService priceService;
    private final NotificationService notificationService;

    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();

    public ReservationService(
        Course course,
        PriceService priceService,
        NotificationService notificationService
    ) {
        this.course = course;
        this.priceService = priceService;
        this.notificationService = notificationService;
    }

    public String reserve(Student student) {

        if (course.seats <= 0) {
            return "FULL";
        }

        int total = priceService.calculatePrice(course, student);

        course.seats--;

        Reservation reservation = new Reservation(
            student.name,
            course.title,
            total
        );

        rows.add(reservation);

        charges.add(total);

        notificationService.notifyReservation(
            student,
            course,
            total
        );

        return "CONFIRMED";
    }
}

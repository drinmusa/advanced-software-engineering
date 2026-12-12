
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NotificationService {

    public final List<String> messages = new ArrayList<>();

    public void notifyReservation(Student student, Course course, int total) {
        String price = String.format(
            Locale.ROOT,
            "%d,%02d €",
            total / 100,
            total % 100
        );

        messages.add(
            student.name + ", " + course.title +
            " u konfirmua për " + price
        );
    }
}

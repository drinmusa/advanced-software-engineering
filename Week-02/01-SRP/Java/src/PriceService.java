
public class PriceService {

    public int calculatePrice(Course course, Student student) {
        int fee = course.fee;

        if ("STUDENT".equals(student.plan)) {
            return (int) (fee * 90L / 100);
        }

        return fee;
    }
}

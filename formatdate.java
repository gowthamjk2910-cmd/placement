package dateandtimeformat;
import java.util.Date;
import java.text.SimpleDateFormat;

public class formatdate {

    public static void main(String[] args) {
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        System.out.println("Current Date: " + sdf.format(d));
    }
}
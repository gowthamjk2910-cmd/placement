package dateandtimeformat;
import java.util.Date;
import java.text.SimpleDateFormat;

public class currentdate {

    public static void main(String[] args) {
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        System.out.println(sdf.format(d));
    }
}
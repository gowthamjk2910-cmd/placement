package dateandtimeformat;
import java.util.Date;
import java.text.SimpleDateFormat;

public class formatdatemonthyear {

    public static void main(String[] args) {
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        System.out.println(sdf.format(d));
        sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println(sdf.format(d));
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println(sdf.format(d));
        sdf = new SimpleDateFormat("dd MMM yyyy");
        System.out.println(sdf.format(d));
    }
}
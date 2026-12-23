package string;

public class stringbuffer {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("java");
        sb.append("programming");
        sb.insert(4, "Language");
        System.out.println(sb);
    }
}
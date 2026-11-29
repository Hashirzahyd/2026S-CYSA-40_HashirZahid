/**
 * Week 3 - Encapsulation test.
 *
 * The field {@code cnic} is private, so it cannot be assigned directly from
 * another class (a.cnic = "..." gives a compile error). It must be set
 * through the public setter instead.
 */
class h {
    private String name;
    private int age;
    private String cnic;

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }
}

public class test1 {
    public static void main(String[] args) {
        h a = new h();
        a.setCnic("3840347675049");
        System.out.println(a.getCnic());
    }
}

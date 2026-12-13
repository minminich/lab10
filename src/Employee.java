public abstract class Employee {
    private static int counter = 0;   
    private final int ssNo;
    private final String name;
    private final String email;

    protected Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public static int getCounter() { return counter; }
    public int getSsNo() { return ssNo; }
    public String getName() { return name; }

    public String getInfo() {
        return name + " (соц. код " + ssNo + ", " + email + ")";
    }
}

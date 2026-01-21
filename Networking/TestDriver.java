public class TestDriver {
    public static void main(String[] arg) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL Driver found!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver not found");
            e.printStackTrace();
        }
    }
}

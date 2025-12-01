public class App {
    public static void main(String[] args) {
        DbConnector connector = new DbConnector(
                "jdbc:postgresql://localhost:5432/testdb",
                "testuser",
                "olirich"
        );

        connector.testConnection();
    }
}

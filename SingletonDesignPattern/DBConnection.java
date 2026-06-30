public class DBConnection {

    private static DBConnection dbConnection;
    private DBConnection () {}

    // Lazy initialization
    public static DBConnection initialDBConnection () {
        if (dbConnection == null) {

            synchronized(DBConnection.class) {
                
                if(dbConnection == null) {
                    dbConnection = new DBConnection();
                }
            }
        }
        return dbConnection;
    }
}
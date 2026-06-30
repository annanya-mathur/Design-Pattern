public class Main {

    public static void main (String[] args) {
        
        DBConnection dbConnection1 = DBConnection.initialDBConnection();
        DBConnection dbConnection2 = DBConnection.initialDBConnection();
        System.out.println(dbConnection1.hashCode());
        System.out.println(dbConnection2.hashCode());
        EagerInitialization eagerInitialization = EagerInitialization.getObject();
        System.out.println(eagerInitialization.hashCode());
    }
}
public class EagerInitialization {

    private static EagerInitialization eagerInitialization = new EagerInitialization();
    
    // Not recommended to use this method as it will create the object even if it is not used. 
    private EagerInitialization () {}
    public static EagerInitialization getObject () {
        return eagerInitialization;
    }
}
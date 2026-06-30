public class EagerInitialization {

    private static EagerInitialization eagerInitialization = new EagerInitialization();

    private EagerInitialization () {}
    public static EagerInitialization getObject () {
        return eagerInitialization;
    }
}
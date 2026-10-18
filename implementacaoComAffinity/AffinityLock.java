public class AffinityLock {

    public static AffinityLock acquireCore(int idNucleo) {
        return new AffinityLock();
    }

    public void release() {
    }
}

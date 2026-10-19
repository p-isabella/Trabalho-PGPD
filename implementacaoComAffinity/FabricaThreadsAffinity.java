import net.openhft.affinity.AffinityStrategies;
import net.openhft.affinity.AffinityThreadFactory;
import java.util.concurrent.ThreadFactory;

public class FabricaThreadsAffinity {
    /** 
    @param nomeBase
    @return
    */
    public static ThreadFactory criar(String nomeBase) {
        return new AffinityThreadFactory(nomeBase, AffinityStrategies.DIFFERENT_CORE);
    }
}
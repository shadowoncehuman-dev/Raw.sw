package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ep5 implements Function1 {
    public final /* synthetic */ qt5 A;
    public final /* synthetic */ int x;
    public final /* synthetic */ ReactHostImpl y;
    public final /* synthetic */ String z;

    public /* synthetic */ ep5(ReactHostImpl reactHostImpl, String str, qt5 qt5Var, int i) {
        this.x = i;
        this.y = reactHostImpl;
        this.z = str;
        this.A = qt5Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        qt5 qt5Var = this.A;
        String str = this.z;
        ReactHostImpl reactHostImpl = this.y;
        ReactInstance reactInstance = (ReactInstance) obj;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                reactInstance.getClass();
                reactHostImpl.n.i(str, "Execute");
                reactInstance.h(qt5Var);
                break;
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                reactInstance.getClass();
                reactHostImpl.n.i(str, "Execute");
                reactInstance.g(qt5Var);
                break;
        }
        return Unit.INSTANCE;
    }
}

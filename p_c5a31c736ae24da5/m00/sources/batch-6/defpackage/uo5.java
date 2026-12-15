package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uo5 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ uo5(ReactHostImpl reactHostImpl, String str, Function1 function1, int i) {
        this.a = i;
        this.b = reactHostImpl;
        this.c = str;
        this.d = function1;
    }

    public final Object a(o77 o77Var) {
        boolean z;
        int i = this.a;
        Function1 function1 = this.d;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                ReactInstance reactInstance = (ReactInstance) o77Var.d();
                if (reactInstance == null) {
                    reactHostImpl.i(dr0.j("callWithExistingReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null);
                    z = false;
                } else {
                    function1.invoke(reactInstance);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ep5 ep5Var = (ep5) function1;
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                ReactInstance reactInstance2 = (ReactInstance) o77Var.d();
                if (reactInstance2 == null) {
                    reactHostImpl.i(dr0.j("callAfterGetOrCreateReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.", null);
                } else {
                    ep5Var.invoke(reactInstance2);
                }
                return null;
        }
    }
}

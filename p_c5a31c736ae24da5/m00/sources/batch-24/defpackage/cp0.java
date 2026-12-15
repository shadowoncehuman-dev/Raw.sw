package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cp0 extends bj2 {
    public final Function1 p;
    public final ConcurrentHashMap q = new ConcurrentHashMap();

    public cp0(Function1 function1) {
        this.p = function1;
    }

    public final Object i(Class cls) {
        ConcurrentHashMap concurrentHashMap = this.q;
        Object obj = concurrentHashMap.get(cls);
        if (obj == null) {
            Object objInvoke = this.p.invoke(cls);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objInvoke);
            obj = objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
        }
        obj.getClass();
        return obj;
    }
}

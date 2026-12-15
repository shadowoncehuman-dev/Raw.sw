package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t83 {
    public final e66 a;
    public final xf7 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final u7 e;
    public final u7 f;
    public final Object g;

    public t83(e66 e66Var, HashMap map, HashMap map2, String... strArr) {
        this.a = e66Var;
        xf7 xf7Var = new xf7(e66Var, map, map2, strArr, e66Var.k, new d70(1, this, t83.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 6));
        this.b = xf7Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new u7(21, this);
        this.f = new u7(22, this);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.g = new Object();
        xf7Var.j = new jd(27, this);
    }

    public final Object a(i47 i47Var) {
        Object objH = this.b.h(i47Var);
        return objH == ov0.x ? objH : Unit.INSTANCE;
    }
}

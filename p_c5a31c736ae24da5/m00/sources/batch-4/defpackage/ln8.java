package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ln8 {
    public static final ln8 c = new ln8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final vm8 a = new vm8();

    public final pn8 a(Class cls) {
        pn8 hn8Var;
        Charset charset = jm8.a;
        if (cls == null) {
            of7.p("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        pn8 pn8Var = (pn8) concurrentHashMap.get(cls);
        if (pn8Var != null) {
            return pn8Var;
        }
        vm8 vm8Var = this.a;
        vm8Var.getClass();
        xe4 xe4Var = rn8.a;
        bm8.class.isAssignableFrom(cls);
        nn8 nn8VarK = vm8Var.a.k(cls);
        if ((nn8VarK.d & 2) == 2) {
            xe4 xe4Var2 = rn8.a;
            yk4 yk4Var = ql8.a;
            hn8Var = new hn8(xe4Var2, nn8VarK.a);
        } else {
            int i = in8.a;
            int i2 = om8.a;
            xe4 xe4Var3 = rn8.a;
            yk4 yk4Var2 = nn8VarK.a() + (-1) != 1 ? ql8.a : null;
            int i3 = zm8.a;
            hn8Var = gn8.u(nn8VarK, xe4Var3, yk4Var2);
        }
        pn8 pn8Var2 = (pn8) concurrentHashMap.putIfAbsent(cls, hn8Var);
        return pn8Var2 != null ? pn8Var2 : hn8Var;
    }
}

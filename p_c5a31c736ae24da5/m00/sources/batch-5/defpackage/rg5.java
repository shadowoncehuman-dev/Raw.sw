package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rg5 {
    public static final rg5 c = new rg5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final no2 a = new no2(1);

    public final ud6 a(Class cls) {
        s02 s02Var;
        ud6 ud6VarW;
        Class cls2;
        a73.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        ud6 ud6Var = (ud6) concurrentHashMap.get(cls);
        if (ud6Var != null) {
            return ud6Var;
        }
        no2 no2Var = this.a;
        no2Var.getClass();
        Class cls3 = xd6.a;
        if (!yl2.class.isAssignableFrom(cls) && (cls2 = xd6.a) != null && !cls2.isAssignableFrom(cls)) {
            p70.s("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        wl5 wl5VarA = ((x04) no2Var.x).a(cls);
        if ((wl5VarA.d & 2) == 2) {
            if (yl2.class.isAssignableFrom(cls)) {
                ud6VarW = new uc4(xd6.c, t02.a, wl5VarA.a);
            } else {
                am7 am7Var = xd6.b;
                s02 s02Var2 = t02.b;
                if (s02Var2 == null) {
                    a66.m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ud6VarW = new uc4(am7Var, s02Var2, wl5VarA.a);
            }
        } else if (yl2.class.isAssignableFrom(cls)) {
            go4 go4Var = ho4.b;
            qs3 qs3Var = rs3.b;
            cm7 cm7Var = xd6.c;
            s02 s02Var3 = bv0.y(wl5VarA.a()) != 1 ? t02.a : null;
            p14 p14Var = q14.b;
            if (!(wl5VarA instanceof wl5)) {
                int[] iArr = tc4.n;
                q80.b();
                return null;
            }
            ud6VarW = tc4.w(wl5VarA, go4Var, qs3Var, cm7Var, s02Var3, p14Var);
        } else {
            go4 go4Var2 = ho4.a;
            qs3 qs3Var2 = rs3.a;
            am7 am7Var2 = xd6.b;
            if (bv0.y(wl5VarA.a()) != 1) {
                s02 s02Var4 = t02.b;
                if (s02Var4 == null) {
                    a66.m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                s02Var = s02Var4;
            } else {
                s02Var = null;
            }
            p14 p14Var2 = q14.a;
            if (!(wl5VarA instanceof wl5)) {
                int[] iArr2 = tc4.n;
                q80.b();
                return null;
            }
            ud6VarW = tc4.w(wl5VarA, go4Var2, qs3Var2, am7Var2, s02Var, p14Var2);
        }
        ud6 ud6Var2 = (ud6) concurrentHashMap.putIfAbsent(cls, ud6VarW);
        return ud6Var2 != null ? ud6Var2 : ud6VarW;
    }
}

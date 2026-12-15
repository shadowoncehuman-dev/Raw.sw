package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class z90 {
    public static final boolean a;

    static {
        Object z46Var;
        try {
            z46Var = Class.forName("java.lang.ClassValue");
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (!(z46Var instanceof z46)) {
            z46Var = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (z46Var instanceof z46) {
            z46Var = obj;
        }
        a = ((Boolean) z46Var).booleanValue();
    }

    public static final bj2 a(Function1 function1) {
        return a ? new fi0(function1) : new cp0(function1);
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mi1 {
    public final int a;
    public final String b;
    public final l71 c;
    public final long d;
    public final long e;
    public final long f;
    public final to4 g;
    public final so4 h;
    public final to4 i;
    public final Context j;

    public mi1(n21 n21Var) {
        so4 so4Var;
        to4 to4Var;
        Context context = (Context) n21Var.z;
        this.j = context;
        l71 l71Var = (l71) n21Var.x;
        if (!((l71Var == null && context == null) ? false : true)) {
            a66.m("Either a non-null context or a base directory path or supplier must be provided.");
            throw null;
        }
        if (l71Var == null && context != null) {
            n21Var.x = new l71(1, this);
        }
        this.a = 1;
        this.b = "image_cache";
        l71 l71Var2 = (l71) n21Var.x;
        l71Var2.getClass();
        this.c = l71Var2;
        this.d = 41943040L;
        this.e = 10485760L;
        this.f = 2097152L;
        this.g = (to4) n21Var.y;
        synchronized (so4.class) {
            try {
                if (so4.y == null) {
                    so4.y = new so4(0);
                }
                so4Var = so4.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.h = so4Var;
        synchronized (to4.class) {
            try {
                if (to4.y == null) {
                    to4.y = new to4(0);
                }
                to4Var = to4.y;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.i = to4Var;
    }
}

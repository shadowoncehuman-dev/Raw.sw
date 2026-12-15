package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v13 {
    public final l71 a;
    public final o71 b;
    public final Context c;
    public final il1 d;
    public final wi1 e;
    public final d31 f;
    public final r57 g;
    public final uo4 h;
    public final d31 i;
    public final mi1 j;
    public final vo4 k;
    public final v05 l;
    public final l85 m;
    public final d66 n;
    public final Set o;
    public final ir1 p;
    public final ir1 q;
    public final boolean r;
    public final mi1 s;
    public final cj2 t;
    public final boolean u;
    public final ta4 v;
    public final lp1 w;

    public v13(u13 u13Var) {
        o71 o71Var;
        uo4 uo4Var;
        ej2.z();
        wq6 wq6Var = u13Var.g;
        wq6Var.getClass();
        this.t = new cj2(wq6Var);
        Object systemService = u13Var.a.getSystemService("activity");
        if (systemService == null) {
            a66.m("Required value was null.");
            throw null;
        }
        this.a = new l71(0, (ActivityManager) systemService);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        synchronized (o71.class) {
            try {
                if (o71.y == null) {
                    o71.y = new o71(0);
                }
                o71Var = o71.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        o71Var.getClass();
        this.b = o71Var;
        Context context = u13Var.a;
        if (context == null) {
            a66.m("Required value was null.");
            throw null;
        }
        this.c = context;
        this.d = u13Var.b;
        this.f = new d31(1);
        synchronized (uo4.class) {
            try {
                if (uo4.y == null) {
                    uo4.y = new uo4(0);
                }
                uo4Var = uo4.y;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        uo4Var.getClass();
        this.h = uo4Var;
        this.i = t78.y;
        Context context2 = u13Var.a;
        ej2.z();
        mi1 mi1Var = new mi1(new n21(context2, 14));
        this.j = mi1Var;
        vo4 vo4VarK = vo4.k();
        vo4VarK.getClass();
        this.k = vo4VarK;
        int i = u13Var.f;
        i = i < 0 ? 30000 : i;
        ej2.z();
        v05 v05Var = u13Var.c;
        this.l = v05Var == null ? new mv2(i) : v05Var;
        j85 j85Var = new j85(new kl4(2));
        this.m = new l85(j85Var);
        this.n = new d66(1);
        Set set = u13Var.d;
        this.o = set == null ? ir1.x : set;
        ir1 ir1Var = ir1.x;
        this.p = ir1Var;
        this.q = ir1Var;
        this.r = u13Var.e;
        this.s = mi1Var;
        this.g = new r57(j85Var.c.d);
        this.u = u13Var.h;
        this.v = u13Var.i;
        this.w = new lp1(19);
        this.e = new wi1(new to4(22), this);
        ej2.z();
    }
}

package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class qg1 {
    public static final yv4 a;
    public static final yv4 b;

    static {
        yv4 yv4VarA = zv4.b;
        if (yv4VarA == null) {
            yv4VarA = zv4.a();
            zv4.b = yv4VarA;
        }
        xv4 xv4VarA = yv4VarA.a();
        c71 c71Var = new c71();
        synchronized (c71Var) {
            c71Var.a = 32;
        }
        c71Var.l();
        c71Var.o(32);
        xv4VarA.a = c71Var;
        xv4VarA.b = new pm4(7);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        xv4VarA.a(5L, timeUnit);
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        timeUnit2.getClass();
        xv4VarA.A = rq7.b(0L, timeUnit2);
        xv4VarA.b(0L, TimeUnit.MINUTES);
        yv4 yv4Var = new yv4(xv4VarA);
        a = yv4Var;
        xv4 xv4VarA2 = yv4Var.a();
        xv4VarA2.y = rq7.b(10L, timeUnit);
        xv4VarA2.A = rq7.b(10L, timeUnit);
        b = new yv4(xv4VarA2);
    }
}

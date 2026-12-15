package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vf3 implements Thread.UncaughtExceptionHandler {
    public static final AtomicBoolean B = new AtomicBoolean(false);
    public static Thread.UncaughtExceptionHandler C;
    public static volatile String D;
    public final pj2 A;
    public final k66 x;
    public final Thread.UncaughtExceptionHandler y;
    public final pj2 z;

    public vf3(k66 k66Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        u7 u7Var = new u7(28);
        u7 u7Var2 = new u7(29);
        this.x = k66Var;
        this.y = uncaughtExceptionHandler;
        this.z = u7Var;
        this.A = u7Var2;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Throwable th2;
        thread.getClass();
        th.getClass();
        try {
            k66 k66Var = this.x;
            String name = thread.getName();
            name.getClass();
            th2 = th;
            try {
                k66Var.y(th2, name, D, ((Number) this.z.invoke()).intValue(), ((Number) this.A.invoke()).longValue());
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.y;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                }
            } catch (Throwable unused) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.y;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th2);
                }
            }
        } catch (Throwable unused2) {
            th2 = th;
        }
    }
}

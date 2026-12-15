package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class di8 implements Thread.UncaughtExceptionHandler {
    public final String x;
    public final /* synthetic */ ii8 y;

    public di8(ii8 ii8Var, String str) {
        this.y = ii8Var;
        this.x = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        yg8 yg8Var = ((ni8) ((ko8) this.y).y).C;
        ni8.g(yg8Var);
        yg8Var.D.c(th, this.x);
    }
}

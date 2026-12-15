package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z77 extends q77 {
    public final Runnable z;

    public z77(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.z = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.z.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.z;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(a51.i(runnable));
        sb.append(", ");
        sb.append(((q77) this).x);
        sb.append(", ");
        return d37.k(sb, ((q77) this).y ? "Blocking" : "Non-blocking", ']');
    }
}

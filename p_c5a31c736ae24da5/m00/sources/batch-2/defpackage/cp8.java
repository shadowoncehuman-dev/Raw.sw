package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cp8 {
    public final fp8 a;
    public int b = 1;
    public long c = a();

    public cp8(fp8 fp8Var) {
        this.a = fp8Var;
    }

    public final long a() {
        fp8 fp8Var = this.a;
        lq7.l(fp8Var);
        long jLongValue = ((Long) xf8.v.a(null)).longValue();
        long jLongValue2 = ((Long) xf8.w.a(null)).longValue();
        for (int i = 1; i < this.b; i++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        fp8Var.h0().getClass();
        return Math.min(jLongValue, jLongValue2) + System.currentTimeMillis();
    }
}

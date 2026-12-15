package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ys2 implements Comparable {
    public final int A;
    public final long B;
    public final rm1 C;
    public final String D;
    public final String E;
    public final long F;
    public final long G;
    public final boolean H;
    public final String x;
    public final xs2 y;
    public final long z;

    public ys2(String str, xs2 xs2Var, long j, int i, long j2, rm1 rm1Var, String str2, String str3, long j3, long j4, boolean z) {
        this.x = str;
        this.y = xs2Var;
        this.z = j;
        this.A = i;
        this.B = j2;
        this.C = rm1Var;
        this.D = str2;
        this.E = str3;
        this.F = j3;
        this.G = j4;
        this.H = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        long j = this.B;
        if (j > jLongValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}

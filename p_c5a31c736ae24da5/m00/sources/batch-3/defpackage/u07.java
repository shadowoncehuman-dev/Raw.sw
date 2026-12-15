package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class u07 {
    public pd7 b;
    public c12 c;
    public tv4 d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final rv4 a = new rv4();
    public ba5 j = new ba5();

    public void a(long j) {
        this.g = j;
    }

    public abstract long b(y05 y05Var);

    public abstract boolean c(y05 y05Var, long j, ba5 ba5Var);

    public void d(boolean z) {
        if (z) {
            this.j = new ba5();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}

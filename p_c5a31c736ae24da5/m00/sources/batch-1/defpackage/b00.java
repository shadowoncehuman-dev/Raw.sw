package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b00 implements zh6 {
    public final d00 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public b00(d00 d00Var, long j, long j2, long j3, long j4, long j5) {
        this.a = d00Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.zh6
    public final boolean b() {
        return true;
    }

    @Override // defpackage.zh6
    public final yh6 d(long j) {
        bi6 bi6Var = new bi6(j, c00.a(this.a.b(j), 0L, this.c, this.d, this.e, this.f));
        return new yh6(bi6Var, bi6Var);
    }

    @Override // defpackage.zh6
    public final long f() {
        return this.b;
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y27 implements pd7 {
    public final pd7 a;
    public final t27 b;
    public v27 g;
    public ue2 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = sq7.b;
    public final y05 c = new y05();

    public y27(pd7 pd7Var, t27 t27Var) {
        this.a = pd7Var;
        this.b = t27Var;
    }

    public final void a(long j, int i, int i2, int i3, od7 od7Var) {
        RuntimeException e;
        int i4;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, od7Var);
            return;
        }
        t78.f("DRM on subtitles is not supported", od7Var == null);
        int i5 = (this.e - i3) - i2;
        try {
            i4 = i5;
            try {
                this.g.f(this.f, i4, i2, u27.c, new w61(this, j, i));
            } catch (RuntimeException e2) {
                e = e2;
                RuntimeException runtimeException = e;
                if (!this.i) {
                    throw runtimeException;
                }
                q40.J("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e3) {
            e = e3;
            i4 = i5;
        }
        int i6 = i4 + i2;
        this.d = i6;
        if (i6 == this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    public final void b(y05 y05Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(y05Var, i, i2);
            return;
        }
        h(i);
        y05Var.k(this.f, this.e, i);
        this.e += i;
    }

    public final int c(o21 o21Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(o21Var, i, z);
        }
        h(i);
        int i2 = o21Var.read(this.f, this.e, i);
        if (i2 != -1) {
            this.e += i2;
            return i2;
        }
        if (z) {
            return -1;
        }
        p70.p();
        return 0;
    }

    public final void g(ue2 ue2Var) {
        ue2Var.n.getClass();
        String str = ue2Var.n;
        t78.g(je4.i(str) == 3);
        boolean zEquals = ue2Var.equals(this.h);
        t27 t27Var = this.b;
        if (!zEquals) {
            this.h = ue2Var;
            this.g = t27Var.e(ue2Var) ? t27Var.k(ue2Var) : null;
        }
        v27 v27Var = this.g;
        pd7 pd7Var = this.a;
        if (v27Var == null) {
            pd7Var.g(ue2Var);
            return;
        }
        te2 te2VarA = ue2Var.a();
        te2VarA.m = je4.p("application/x-media3-cues");
        te2VarA.j = str;
        te2VarA.r = Long.MAX_VALUE;
        te2VarA.K = t27Var.o(ue2Var);
        d37.m(te2VarA, pd7Var);
    }

    public final void h(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }
}

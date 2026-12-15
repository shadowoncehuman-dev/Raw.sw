package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hn8 implements pn8 {
    public final uk8 a;
    public final xe4 b;

    public hn8(xe4 xe4Var, uk8 uk8Var) {
        yk4 yk4Var = ql8.a;
        this.b = xe4Var;
        this.a = uk8Var;
    }

    @Override // defpackage.pn8
    public final bm8 a() {
        uk8 uk8Var = this.a;
        if (uk8Var instanceof bm8) {
            return (bm8) ((bm8) uk8Var).n(4);
        }
        xl8 xl8Var = (xl8) ((bm8) uk8Var).n(5);
        boolean zE = xl8Var.y.e();
        bm8 bm8Var = xl8Var.y;
        if (!zE) {
            return bm8Var;
        }
        bm8Var.getClass();
        ln8.c.a(bm8Var.getClass()).g(bm8Var);
        bm8Var.f();
        return xl8Var.y;
    }

    @Override // defpackage.pn8
    public final int b(bm8 bm8Var) {
        return bm8Var.zzc.hashCode();
    }

    @Override // defpackage.pn8
    public final void c(Object obj, Object obj2) {
        rn8.b(obj, obj2);
    }

    @Override // defpackage.pn8
    public final boolean d(bm8 bm8Var, bm8 bm8Var2) {
        return bm8Var.zzc.equals(bm8Var2.zzc);
    }

    @Override // defpackage.pn8
    public final void e(Object obj, jv6 jv6Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.pn8
    public final boolean f(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.pn8
    public final void g(Object obj) {
        this.b.getClass();
        co8 co8Var = ((bm8) obj).zzc;
        if (co8Var.e) {
            co8Var.e = false;
        }
        yk4 yk4Var = ql8.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.pn8
    public final int h(uk8 uk8Var) {
        co8 co8Var = ((bm8) uk8Var).zzc;
        int i = co8Var.d;
        if (i != -1) {
            return i;
        }
        int iO = 0;
        for (int i2 = 0; i2 < co8Var.a; i2++) {
            int i3 = co8Var.b[i2] >>> 3;
            el8 el8Var = (el8) co8Var.c[i2];
            int iR = hl8.r(8);
            int iR2 = hl8.r(i3) + hl8.r(16);
            int iR3 = hl8.r(24);
            int iC = el8Var.c();
            iO += iR + iR + iR2 + d37.o(iC, iC, iR3);
        }
        co8Var.d = iO;
        return iO;
    }

    @Override // defpackage.pn8
    public final void i(Object obj, byte[] bArr, int i, int i2, yk8 yk8Var) {
        bm8 bm8Var = (bm8) obj;
        if (bm8Var.zzc == co8.f) {
            bm8Var.zzc = co8.a();
        }
        obj.getClass();
        throw new ClassCastException();
    }
}

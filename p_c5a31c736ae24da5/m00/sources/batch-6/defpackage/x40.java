package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x40 implements tv4 {
    public Object A;
    public long x;
    public long y;
    public Object z;

    public x40(long j, int i) {
        t78.s(((q9) this.z) == null);
        this.x = j;
        this.y = j + ((long) i);
    }

    public boolean a(boolean z, boolean z2, long j) {
        wn8 wn8Var = (wn8) this.A;
        wn8Var.f1();
        wn8Var.h1();
        ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
        boolean zA = ni8Var.a();
        yg8 yg8Var = ni8Var.C;
        if (zA) {
            ph8 ph8Var = ni8Var.B;
            ni8.e(ph8Var);
            py6 py6Var = ph8Var.N;
            ni8Var.H.getClass();
            py6Var.h(System.currentTimeMillis());
        }
        long j2 = j - this.x;
        if (!z && j2 < 1000) {
            ni8.g(yg8Var);
            yg8Var.L.c(Long.valueOf(j2), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z2) {
            j2 = j - this.y;
            this.y = j;
        }
        ni8.g(yg8Var);
        yg8Var.L.c(Long.valueOf(j2), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !ni8Var.A.u1();
        wl8 wl8Var = ni8Var.I;
        ni8.f(wl8Var);
        qp8.X1(wl8Var.m1(z3), bundle, true);
        if (!z2) {
            fl8 fl8Var = ni8Var.J;
            ni8.f(fl8Var);
            fl8Var.n1("auto", "_e", bundle);
        }
        this.x = j;
        qn8 qn8Var = (qn8) this.z;
        qn8Var.c();
        qn8Var.b(((Long) xf8.q0.a(null)).longValue());
        return true;
    }

    public long b(b12 b12Var) {
        long j = this.y;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.y = -1L;
        return j2;
    }

    public zh6 e() {
        t78.s(this.x != -1);
        return new tu((ma2) this.z, this.x, 1);
    }

    public void g(long j) {
        long[] jArr = (long[]) ((ba5) this.A).x;
        this.y = jArr[sq7.f(jArr, j, true)];
    }

    public x40(String str, byte[] bArr, long j, long j2) {
        this.z = str;
        this.A = bArr;
        this.x = j;
        this.y = j2;
    }
}

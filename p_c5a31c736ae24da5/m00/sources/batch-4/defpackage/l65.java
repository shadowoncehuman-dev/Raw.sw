package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l65 implements pd7 {
    public final rc6 a;
    public final d68 b = new d68(14, false);
    public final od4 c = new od4(1);
    public long d = -9223372036854775807L;
    public final /* synthetic */ m65 e;

    public l65(m65 m65Var, r9 r9Var) {
        this.e = m65Var;
        this.a = new rc6(r9Var, null, null);
    }

    @Override // defpackage.pd7
    public final void a(long j, int i, int i2, int i3, od7 od7Var) {
        long jI;
        long jR;
        this.a.a(j, i, i2, i3, od7Var);
        while (this.a.x(false)) {
            od4 od4Var = this.c;
            od4Var.x();
            if (this.a.C(this.b, od4Var, 0, false) == -4) {
                od4Var.A();
            } else {
                od4Var = null;
            }
            if (od4Var != null) {
                long j2 = ((i61) od4Var).D;
                jd4 jd4VarL = this.e.z.l(od4Var);
                if (jd4VarL != null) {
                    ev1 ev1Var = (ev1) jd4VarL.a[0];
                    String str = ev1Var.a;
                    String str2 = ev1Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            jR = sq7.R(sq7.q(ev1Var.e));
                        } catch (b15 unused) {
                            jR = -9223372036854775807L;
                        }
                        if (jR != -9223372036854775807L) {
                            k65 k65Var = new k65(j2, jR);
                            Handler handler = this.e.A;
                            handler.sendMessage(handler.obtainMessage(1, k65Var));
                        }
                    }
                }
            }
        }
        rc6 rc6Var = this.a;
        oc6 oc6Var = rc6Var.a;
        synchronized (rc6Var) {
            int i4 = rc6Var.s;
            jI = i4 == 0 ? -1L : rc6Var.i(i4);
        }
        oc6Var.a(jI);
    }

    @Override // defpackage.pd7
    public final void b(y05 y05Var, int i, int i2) {
        this.a.b(y05Var, i, 0);
    }

    @Override // defpackage.pd7
    public final int c(o21 o21Var, int i, boolean z) {
        return this.a.c(o21Var, i, z);
    }

    @Override // defpackage.pd7
    public final void g(ue2 ue2Var) {
        this.a.g(ue2Var);
    }
}

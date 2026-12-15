package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d15 implements iu3 {
    public final h07 A;
    public final c15 B;
    public volatile Object C;
    public final long x = au3.g.getAndIncrement();
    public final f31 y;
    public final int z;

    public d15(w21 w21Var, f31 f31Var, int i, c15 c15Var) {
        this.A = new h07(w21Var);
        this.y = f31Var;
        this.z = i;
        this.B = c15Var;
    }

    @Override // defpackage.iu3
    public final void b() {
        this.A.y = 0L;
        a31 a31Var = new a31(this.A, this.y);
        try {
            a31Var.e();
            Uri uriB = this.A.x.b();
            uriB.getClass();
            this.C = this.B.r(uriB, a31Var);
        } finally {
            sq7.h(a31Var);
        }
    }

    @Override // defpackage.iu3
    public final void c() {
    }
}

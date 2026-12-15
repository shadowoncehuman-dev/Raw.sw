package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class t74 implements Runnable {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ r64 B;
    public final /* synthetic */ zp0 x;
    public final /* synthetic */ s64 y;
    public final /* synthetic */ boolean z;

    public /* synthetic */ t74(zp0 zp0Var, s64 s64Var, boolean z, boolean z2, r64 r64Var) {
        this.x = zp0Var;
        this.y = s64Var;
        this.z = z;
        this.A = z2;
        this.B = r64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l74 l74Var = ((x74) this.x.A).g;
        p75 p75Var = l74Var.t;
        ml6.N(p75Var, this.y);
        int iB0 = p75Var.b0();
        if (this.z) {
            if (iB0 == 1) {
                if (p75Var.m0(2)) {
                    p75Var.b();
                }
            } else if (iB0 == 4 && p75Var.m0(4)) {
                p75Var.z();
            }
        }
        boolean z = this.A;
        if (z && p75Var.m0(1)) {
            p75Var.j0();
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{31, 2}) {
            t78.s(!false);
            sparseBooleanArray.append(i, true);
        }
        if (z) {
            t78.s(!false);
            sparseBooleanArray.append(1, true);
        }
        t78.s(!false);
        l74Var.p(this.B);
    }
}

package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fv2 extends hv2 {
    public final /* synthetic */ int d;
    public final ab0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fv2(s26 s26Var, yv4 yv4Var, zt0 zt0Var, ab0 ab0Var, int i) {
        super(s26Var, yv4Var, zt0Var);
        this.d = i;
        this.e = ab0Var;
    }

    @Override // defpackage.hv2
    public final Object a(wv4 wv4Var, Object[] objArr) {
        int i = this.d;
        ab0 ab0Var = this.e;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return ab0Var.n(wv4Var);
            default:
                xa0 xa0Var = (xa0) ab0Var.n(wv4Var);
                rt0 rt0Var = (rt0) objArr[objArr.length - 1];
                try {
                    xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
                    xc0Var.u();
                    xc0Var.w(new in3(xa0Var, 2));
                    xa0Var.i(new qh(xc0Var));
                    return xc0Var.s();
                } catch (Exception e) {
                    q40.F(e, rt0Var);
                    return ov0.x;
                }
        }
    }
}

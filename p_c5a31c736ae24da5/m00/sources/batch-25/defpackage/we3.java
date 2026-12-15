package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class we3 extends ue3 {
    public final ge3 j;
    public final List k;
    public final int l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we3(sc3 sc3Var, ge3 ge3Var) {
        super(sc3Var, ge3Var, (String) null, 12);
        sc3Var.getClass();
        this.j = ge3Var;
        List listB1 = gl0.b1(ge3Var.x.keySet());
        this.k = listB1;
        this.l = listB1.size() * 2;
        this.m = -1;
    }

    @Override // defpackage.ue3, defpackage.w2
    public final md3 D(String str) {
        str.getClass();
        return this.m % 2 == 0 ? od3.b(str) : (md3) x14.S(this.j, str);
    }

    @Override // defpackage.ue3, defpackage.w2
    public final String P(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return (String) this.k.get(i / 2);
    }

    @Override // defpackage.ue3, defpackage.w2
    public final md3 R() {
        return this.j;
    }

    @Override // defpackage.ue3
    /* JADX INFO: renamed from: W */
    public final ge3 R() {
        return this.j;
    }

    @Override // defpackage.ue3, defpackage.w2
    public final void a(pj6 pj6Var) {
        pj6Var.getClass();
    }

    @Override // defpackage.ue3
    public final int h(pj6 pj6Var) {
        pj6Var.getClass();
        int i = this.m;
        if (i >= this.l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.m = i2;
        return i2;
    }
}

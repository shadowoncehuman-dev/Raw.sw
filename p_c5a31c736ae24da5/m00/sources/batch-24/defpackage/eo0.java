package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eo0 extends b40 {
    public final sc3 A;
    public int B;

    public eo0(sw swVar, sc3 sc3Var) {
        super(swVar);
        this.A = sc3Var;
    }

    public final void i() {
        ((b40) this).y = true;
        this.B++;
    }

    public final void k() {
        ((b40) this).y = false;
        sw swVar = (sw) ((b40) this).z;
        swVar.N("\n");
        int i = this.B;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.A.a.d;
            str.getClass();
            swVar.N(str);
        }
    }

    public final void l() {
        if (((b40) this).y) {
            ((b40) this).y = false;
        } else {
            k();
        }
    }

    public final void u() {
        n(' ');
    }

    public final void v() {
        this.B--;
    }
}

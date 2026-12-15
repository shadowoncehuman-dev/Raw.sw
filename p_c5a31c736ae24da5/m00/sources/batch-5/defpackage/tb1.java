package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tb1 extends ac1 implements Comparable {
    public final int B;
    public final int C;

    public tb1(int i, md7 md7Var, int i2, wb1 wb1Var, int i3) {
        int i4;
        super(i, md7Var, i2);
        this.B = py.n(i3, wb1Var.B0) ? 1 : 0;
        ue2 ue2Var = ((ac1) this).A;
        int i5 = ue2Var.u;
        int i6 = -1;
        if (i5 != -1 && (i4 = ue2Var.v) != -1) {
            i6 = i5 * i4;
        }
        this.C = i6;
    }

    public final int a() {
        return this.B;
    }

    public final /* bridge */ /* synthetic */ boolean b(ac1 ac1Var) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.C, ((tb1) obj).C);
    }
}

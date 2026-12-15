package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class sh1 extends ee1 {
    public int m;

    public sh1(w28 w28Var) {
        super(w28Var);
        if (w28Var instanceof ut2) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.ee1
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (yd1 yd1Var : this.k) {
            yd1Var.a(yd1Var);
        }
    }
}

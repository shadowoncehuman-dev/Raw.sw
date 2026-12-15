package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v56 extends v2 {
    public int A;
    public final /* synthetic */ w56 B;
    public int z;

    public v56(w56 w56Var) {
        this.B = w56Var;
        this.z = w56Var.A;
        this.A = w56Var.z;
    }

    @Override // defpackage.v2
    public final void a() {
        int i = this.z;
        if (i == 0) {
            this.x = 2;
            return;
        }
        w56 w56Var = this.B;
        Object[] objArr = w56Var.x;
        int i2 = this.A;
        this.y = objArr[i2];
        this.x = 1;
        this.A = (i2 + 1) % w56Var.y;
        this.z = i - 1;
    }
}

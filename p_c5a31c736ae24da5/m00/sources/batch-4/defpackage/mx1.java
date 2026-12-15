package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mx1 implements mt3, k74, bs0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ mx1(int i, int i2, int i3) {
        this.x = i3;
        this.y = i;
        this.z = i2;
    }

    public void accept(Object obj) {
        switch (this.x) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((p75) obj).E(this.y, this.z);
                break;
            default:
                ((p75) obj).s0(this.y, this.z);
                break;
        }
    }

    public void e(q64 q64Var, int i) {
        q64Var.c(i, this.y, this.z);
    }

    public void invoke(Object obj) {
        ((o55) obj).O(this.y, this.z);
    }
}

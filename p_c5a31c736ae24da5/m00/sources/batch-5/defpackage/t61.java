package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class t61 implements mt3, kk2, bs0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;

    public /* synthetic */ t61(y9 y9Var, int i, p55 p55Var, p55 p55Var2) {
        this.x = 0;
        this.y = i;
    }

    public void accept(Object obj) {
        int i = this.x;
        int i2 = this.y;
        p75 p75Var = (p75) obj;
        switch (i) {
            case 4:
                p75Var.c0(i2);
                break;
            case 5:
                p75Var.F(i2);
                break;
            case 6:
                p75Var.n0(i2);
                break;
            default:
                p75Var.J0(i2);
                break;
        }
    }

    public Object apply(Object obj) {
        return Integer.valueOf(this.y);
    }

    public void invoke(Object obj) {
        int i = this.x;
        int i2 = this.y;
        switch (i) {
            case 0:
                z9 z9Var = (z9) obj;
                z9Var.getClass();
                z9Var.b(i2);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((o55) obj).d(i2);
                break;
            default:
                ((o55) obj).s(i2);
                break;
        }
    }

    public /* synthetic */ t61(int i, int i2) {
        this.x = i2;
        this.y = i;
    }
}

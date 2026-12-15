package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q03 extends qz0 {
    public final /* synthetic */ i03 A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q03(int i, int i2, i03 i03Var) {
        super(i, i2);
        this.A = i03Var;
    }

    public final void i(Object obj) {
        this.A.t((Bitmap) obj);
    }

    public final void j() {
        this.A.a(new Exception("Loading bitmap failed"));
    }

    public final void m() {
    }
}

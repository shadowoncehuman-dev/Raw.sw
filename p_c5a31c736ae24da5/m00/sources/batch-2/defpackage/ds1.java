package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ds1 implements yf0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ fs1 y;

    public /* synthetic */ ds1(fs1 fs1Var, int i) {
        this.x = i;
        this.y = fs1Var;
    }

    @Override // defpackage.yf0
    public final void c() {
        int i = this.x;
        fs1 fs1Var = this.y;
        switch (i) {
            case 0:
                CheckableImageButton checkableImageButton = fs1Var.z;
                eo7.V(checkableImageButton, fs1Var.C, checkableImageButton.getContentDescription());
                break;
            default:
                CheckableImageButton checkableImageButton2 = fs1Var.D;
                eo7.V(checkableImageButton2, fs1Var.L, checkableImageButton2.getContentDescription());
                break;
        }
    }
}

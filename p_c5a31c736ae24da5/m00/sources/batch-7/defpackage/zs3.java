package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zs3 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ct3 y;

    public /* synthetic */ zs3(ct3 ct3Var, int i) {
        this.x = i;
        this.y = ct3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        ct3 ct3Var = this.y;
        switch (i) {
            case 0:
                gn1 gn1Var = ct3Var.z;
                if (gn1Var != null) {
                    gn1Var.setListSelectionHidden(true);
                    gn1Var.requestLayout();
                }
                break;
            default:
                gn1 gn1Var2 = ct3Var.z;
                if (gn1Var2 != null && gn1Var2.isAttachedToWindow() && ct3Var.z.getCount() > ct3Var.z.getChildCount() && ct3Var.z.getChildCount() <= ct3Var.J) {
                    ct3Var.W.setInputMethodMode(2);
                    ct3Var.d();
                    break;
                }
                break;
        }
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ge2 extends uu5 {
    public ee2 x;
    public int y;

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i4 - i2;
        if (i5 != this.y) {
            this.y = i5;
            ee2 ee2Var = this.x;
            if (ee2Var != null) {
                fk fkVar = (fk) ee2Var;
                if (fkVar.f != i5) {
                    fkVar.f = i5;
                    fkVar.i();
                }
            }
        }
    }

    public void setContentSizeChangeDelegate(ee2 ee2Var) {
        this.x = ee2Var;
    }
}

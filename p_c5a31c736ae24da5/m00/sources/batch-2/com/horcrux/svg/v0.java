package com.horcrux.svg;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v0 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Runnable y;

    public /* synthetic */ v0(int i, Runnable runnable) {
        this.x = i;
        this.y = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Runnable runnable = this.y;
        switch (i) {
            case 0:
                SvgView svgViewByTag = SvgViewManager.getSvgViewByTag(((w0) runnable).x);
                if (svgViewByTag != null) {
                    svgViewByTag.setToDataUrlTask(new v0(2, this));
                    break;
                }
                break;
            case 1:
                w0 w0Var = (w0) runnable;
                SvgViewModule.toDataURL(w0Var.x, w0Var.y, w0Var.z, w0Var.A + 1);
                break;
            default:
                w0 w0Var2 = (w0) ((v0) runnable).y;
                SvgViewModule.toDataURL(w0Var2.x, w0Var2.y, w0Var2.z, w0Var2.A + 1);
                break;
        }
    }
}

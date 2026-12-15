package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uy3 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ry3 y;

    public /* synthetic */ uy3(ry3 ry3Var, int i) {
        this.x = i;
        this.y = ry3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        py3 py3Var = py3.C;
        ry3 ry3Var = this.y;
        switch (i) {
            case 0:
                WeakHashMap weakHashMap = nw7.a;
                if (ry3Var.isAttachedToWindow()) {
                    ry3Var.I = false;
                    ry3Var.K.add(py3Var);
                    oz3 oz3Var = ry3Var.E;
                    oz3Var.C.clear();
                    oz3Var.y.cancel();
                    if (!oz3Var.isVisible()) {
                        oz3Var.q0 = 1;
                    }
                    ry3Var.setProgress(0.0f);
                }
                break;
            case 1:
                WeakHashMap weakHashMap2 = nw7.a;
                if (ry3Var.isAttachedToWindow()) {
                    ry3Var.K.add(py3Var);
                    ry3Var.E.o();
                }
                break;
            default:
                WeakHashMap weakHashMap3 = nw7.a;
                if (ry3Var.isAttachedToWindow()) {
                    ry3Var.I = false;
                    ry3Var.E.l();
                }
                break;
        }
    }
}

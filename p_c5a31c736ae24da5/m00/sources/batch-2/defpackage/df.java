package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class df implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ qf y;

    public /* synthetic */ df(qf qfVar, int i) {
        this.x = i;
        this.y = qfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.x;
        qf qfVar = this.y;
        switch (i) {
            case 0:
                if ((qfVar.w0 & 1) != 0) {
                    qfVar.w(0);
                }
                if ((qfVar.w0 & 4096) != 0) {
                    qfVar.w(108);
                }
                qfVar.v0 = false;
                qfVar.w0 = 0;
                break;
            default:
                qfVar.S.showAtLocation(qfVar.R, 55, 0, 0);
                cy7 cy7Var = qfVar.U;
                if (cy7Var != null) {
                    cy7Var.b();
                }
                if (qfVar.W && (viewGroup = qfVar.X) != null && viewGroup.isLaidOut()) {
                    qfVar.R.setAlpha(0.0f);
                    cy7 cy7VarB = nw7.b(qfVar.R);
                    cy7VarB.a(1.0f);
                    qfVar.U = cy7VarB;
                    cy7VarB.d(new ef(0, this));
                } else {
                    qfVar.R.setAlpha(1.0f);
                    qfVar.R.setVisibility(0);
                }
                break;
        }
    }
}

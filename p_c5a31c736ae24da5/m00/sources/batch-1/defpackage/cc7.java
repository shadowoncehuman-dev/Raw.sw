package defpackage;

import androidx.appcompat.widget.Toolbar;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cc7 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Toolbar y;

    public /* synthetic */ cc7(Toolbar toolbar, int i) {
        this.x = i;
        this.y = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Toolbar toolbar = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ec7 ec7Var = toolbar.m0;
                mb4 mb4Var = ec7Var == null ? null : ec7Var.y;
                if (mb4Var != null) {
                    mb4Var.collapseActionView();
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}

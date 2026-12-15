package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qh implements i7, ib0, jb0 {
    public final /* synthetic */ xc0 x;

    public /* synthetic */ qh(xc0 xc0Var) {
        this.x = xc0Var;
    }

    public void D(xa0 xa0Var, l46 l46Var) {
        this.x.resumeWith(l46Var);
    }

    public void P(xa0 xa0Var, Throwable th) {
        this.x.resumeWith(new z46(th));
    }

    public void h(Object obj) {
        xc0 xc0Var = this.x;
        if (xc0Var.t() instanceof mp4) {
            xc0Var.resumeWith(obj);
        }
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        xc0 xc0Var = this.x;
        if (xc0Var.t() instanceof ad0) {
            return;
        }
        xc0Var.resumeWith(new z46(iOException));
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        this.x.resumeWith(m46Var);
    }
}

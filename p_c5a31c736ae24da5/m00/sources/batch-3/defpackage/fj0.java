package defpackage;

import android.content.ClipboardManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fj0 {
    public boolean a = true;
    public long b = -1L;
    public final ej0 c;
    public final ClipboardManager d;

    public fj0(lj0 lj0Var) {
        Object z46Var;
        this.c = new ej0(lj0Var, this);
        try {
            z46Var = lj0Var.b();
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        this.d = (ClipboardManager) (z46Var instanceof z46 ? null : z46Var);
    }
}

package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class x38 extends w38 {
    public n53 r;

    public x38(h48 h48Var, WindowInsets windowInsets) {
        super(h48Var, windowInsets);
        this.r = null;
    }

    @Override // defpackage.e48
    public h48 b() {
        return h48.g(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.e48
    public h48 c() {
        return h48.g(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.e48
    public final n53 k() {
        if (this.r == null) {
            WindowInsets windowInsets = this.c;
            this.r = n53.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.r;
    }

    @Override // defpackage.e48
    public boolean r() {
        return this.c.isConsumed();
    }

    @Override // defpackage.e48
    public void x(n53 n53Var) {
        this.r = n53Var;
    }
}

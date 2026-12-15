package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k40 {
    public boolean a;
    public boolean b;

    public final void a(fe6 fe6Var) {
        if (this.a && this.b) {
            if (!fe6Var.b0) {
                fe6Var.d0 = true;
            }
            if (fe6Var.d0) {
                fe6Var.d0 = false;
                uf2 fragment = fe6Var.getFragment();
                if (fragment != null) {
                    fragment.Z();
                }
            }
        }
    }
}

package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ne0 extends af7 {
    public boolean a = false;
    public final ViewGroup b;

    public ne0(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    public final void b() {
        bj2.x(this.b, false);
    }

    public final void c(ze7 ze7Var) {
        if (!this.a) {
            bj2.x(this.b, false);
        }
        ze7Var.C(this);
    }

    public final void f() {
        bj2.x(this.b, true);
    }

    public final void g(ze7 ze7Var) {
        bj2.x(this.b, false);
        this.a = true;
    }
}

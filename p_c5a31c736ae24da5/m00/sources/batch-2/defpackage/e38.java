package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e38 {
    public final n53 a;
    public final n53 b;

    public e38(WindowInsetsAnimation.Bounds bounds) {
        this.a = n53.d(ar5.y(bounds));
        this.b = n53.d(ar5.f(bounds));
    }

    public final String toString() {
        return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
    }

    public e38(n53 n53Var, n53 n53Var2) {
        this.a = n53Var;
        this.b = n53Var2;
    }
}

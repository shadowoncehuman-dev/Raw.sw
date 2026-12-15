package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ek implements rl1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ t12 y;

    public ek(t12 t12Var, int i) {
        this.y = t12Var;
        this.x = i;
    }

    public final Drawable k(Drawable drawable) {
        return this.y.d(this.x, drawable);
    }

    public final Drawable o() {
        return this.y.c(this.x);
    }
}

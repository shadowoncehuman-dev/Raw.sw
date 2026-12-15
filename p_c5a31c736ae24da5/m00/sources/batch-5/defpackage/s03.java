package defpackage;

import android.graphics.drawable.Animatable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s03 extends cx {
    public final u41 y;
    public long z = -1L;

    public s03(u41 u41Var) {
        this.y = u41Var;
    }

    public final void d(String str, Object obj, Animatable animatable) {
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.z;
        u41 u41Var = this.y;
        u41Var.s = jCurrentTimeMillis;
        u41Var.invalidateSelf();
    }

    public final void h(Object obj, String str) {
        str.getClass();
        this.z = System.currentTimeMillis();
    }
}

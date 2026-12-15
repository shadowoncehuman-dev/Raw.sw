package defpackage;

import android.graphics.Canvas;
import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ou5 extends bd0 implements mt5 {
    public final int x;
    public final r87 y;

    public ou5(int i, r87 r87Var) {
        r87Var.getClass();
        this.x = i;
        this.y = r87Var;
    }

    public final void a(int i, int i2, Canvas canvas, Layout layout) {
        canvas.getClass();
        s87.a(i, i2, canvas, layout, this.x, this.y, new y32(4));
    }
}

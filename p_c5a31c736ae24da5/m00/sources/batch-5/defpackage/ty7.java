package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ty7 {
    public static final wy7 a;
    public static final le0 b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new xy7();
        } else {
            a = new wy7();
        }
        b = new le0(Float.class, "translationAlpha", 6);
        new le0(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.E(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) {
        a.F(view, i);
    }
}

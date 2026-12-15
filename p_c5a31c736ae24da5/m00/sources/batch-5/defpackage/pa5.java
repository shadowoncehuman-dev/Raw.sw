package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pa5 {
    public static final pa5 a = new pa5();
    public static ArrayList b;
    public static ArrayList c;

    public final void a(Layout layout, Canvas canvas, Path path, Paint paint) {
        layout.getClass();
        canvas.getClass();
        if (path != null) {
            if (b == null) {
                b = new ArrayList();
            }
            if (c == null) {
                c = new ArrayList();
            }
        }
        a44.l(layout, canvas, b, c, path, paint);
    }
}

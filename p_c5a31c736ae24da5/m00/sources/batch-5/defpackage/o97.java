package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.horcrux.svg.z0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o97 extends z0 {
    public String N;
    public int O;
    public int P;
    public ua6 Q;

    public final void draw(Canvas canvas, Paint paint, float f) {
        i(canvas, paint, f);
    }

    public final Path getPath(Canvas canvas, Paint paint) {
        return p(canvas, paint);
    }

    public final void r(String str) {
        if (str == null) {
            of7.p("Name is null");
        } else if (!str.equals("align") && !str.equals("stretch")) {
            p70.s("No enum constant com.horcrux.svg.TextProperties.TextPathMethod.".concat(str));
        }
        invalidate();
    }

    public final void m() {
    }

    public final void n() {
    }
}

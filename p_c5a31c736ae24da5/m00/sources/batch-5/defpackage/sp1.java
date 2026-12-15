package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sp1 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public sp1(Context context) {
        boolean zA = oc8.A(context, R.attr.elevationOverlayEnabled, false);
        int iK = qj8.k(context, R.attr.elevationOverlayColor, 0);
        int iK2 = qj8.k(context, R.attr.elevationOverlayAccentColor, 0);
        int iK3 = qj8.k(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zA;
        this.b = iK;
        this.c = iK2;
        this.d = iK3;
        this.e = f2;
    }

    public final int a(float f2, int i) {
        int i2;
        if (!this.a || dm0.e(i, 255) != this.d) {
            return i;
        }
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iR = qj8.r(fMin, dm0.e(i, 255), this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iR = dm0.c(dm0.e(i2, f), iR);
        }
        return dm0.e(iR, iAlpha);
    }
}

package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.react.bridge.ReadableArray;
import com.horcrux.svg.SVGLength;
import com.horcrux.svg.n;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o50 {
    public final int a;
    public final ua6[] b;
    public ReadableArray c;
    public final boolean d;
    public boolean e;
    public Matrix f;
    public Rect g;
    public n h;

    public o50(int i, ua6[] ua6VarArr, int i2) {
        this.a = i;
        this.b = ua6VarArr;
        this.d = i2 == 1;
    }

    public final double a(ua6 ua6Var, double d, float f, float f2) {
        return to.i(ua6Var, d, (this.d && ua6Var.b == SVGLength.UnitType.NUMBER) ? d : f, f2);
    }
}

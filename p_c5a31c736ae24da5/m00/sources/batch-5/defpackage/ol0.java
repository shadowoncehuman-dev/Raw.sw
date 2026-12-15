package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ol0 extends rb {
    public final pj4 e;
    public final ReactApplicationContext f;
    public int g;
    public int h;
    public int i;
    public int j;
    public ReadableMap k;
    public boolean l;

    public ol0(ReadableMap readableMap, pj4 pj4Var, ReactApplicationContext reactApplicationContext) {
        this.e = pj4Var;
        this.f = reactApplicationContext;
        f(readableMap);
    }

    public final String c() {
        int i = ((rb) this).d;
        int i2 = this.g;
        int i3 = this.h;
        int i4 = this.i;
        int i5 = this.j;
        StringBuilder sbN = dr0.n(i, "ColorAnimatedNode[", i2, "]: r: ", "  g: ");
        dr0.r(sbN, i3, " b: ", i4, " a: ");
        sbN.append(i5);
        return sbN.toString();
    }

    public final int e() {
        g();
        int i = this.g;
        pj4 pj4Var = this.e;
        mr7 mr7Var = (mr7) pj4Var.i(i);
        mr7 mr7Var2 = (mr7) pj4Var.i(this.h);
        mr7 mr7Var3 = (mr7) pj4Var.i(this.i);
        mr7 mr7Var4 = (mr7) pj4Var.i(this.j);
        return (Math.max(0, Math.min(255, vl8.J((mr7Var4 != null ? mr7Var4.e : 0.0d) * 255.0d))) << 24) | (Math.max(0, Math.min(255, vl8.J(mr7Var != null ? mr7Var.e : 0.0d))) << 16) | (Math.max(0, Math.min(255, vl8.J(mr7Var2 != null ? mr7Var2.e : 0.0d))) << 8) | Math.max(0, Math.min(255, vl8.J(mr7Var3 != null ? mr7Var3.e : 0.0d)));
    }

    public final void f(ReadableMap readableMap) {
        this.g = readableMap.getInt("r");
        this.h = readableMap.getInt("g");
        this.i = readableMap.getInt("b");
        this.j = readableMap.getInt("a");
        this.k = readableMap.getMap("nativeColor");
        this.l = false;
        g();
    }

    public final void g() {
        Integer color;
        if (this.k == null || this.l) {
            return;
        }
        Context currentActivity = this.f.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = to.n(this);
        }
        if (currentActivity == null || (color = ColorPropConverter.getColor(this.k, currentActivity)) == null) {
            return;
        }
        int iIntValue = color.intValue();
        int i = this.g;
        pj4 pj4Var = this.e;
        mr7 mr7Var = (mr7) pj4Var.i(i);
        mr7 mr7Var2 = (mr7) pj4Var.i(this.h);
        mr7 mr7Var3 = (mr7) pj4Var.i(this.i);
        mr7 mr7Var4 = (mr7) pj4Var.i(this.j);
        if (mr7Var != null) {
            mr7Var.e = Color.red(iIntValue);
        }
        if (mr7Var2 != null) {
            mr7Var2.e = Color.green(iIntValue);
        }
        if (mr7Var3 != null) {
            mr7Var3.e = Color.blue(iIntValue);
        }
        if (mr7Var4 != null) {
            mr7Var4.e = ((double) Color.alpha(iIntValue)) / 255.0d;
        }
        this.l = true;
    }
}

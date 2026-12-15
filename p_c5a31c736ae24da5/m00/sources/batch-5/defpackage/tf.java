package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tf {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static tf c;
    public d46 a;

    public static synchronized tf a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return d46.f(i, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            tf tfVar = new tf();
            c = tfVar;
            tfVar.a = d46.c();
            d46 d46Var = c.a;
            sa6 sa6Var = new sa6();
            synchronized (d46Var) {
                d46Var.e = sa6Var;
            }
        }
    }

    public static void e(Drawable drawable, zp0 zp0Var, int[] iArr) {
        PorterDuff.Mode mode = d46.f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = zp0Var.y;
        if (!z && !zp0Var.x) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        ColorStateList colorStateList = z ? (ColorStateList) zp0Var.z : null;
        PorterDuff.Mode mode2 = zp0Var.x ? (PorterDuff.Mode) zp0Var.A : d46.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterF = d46.f(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.d(context, i);
    }
}

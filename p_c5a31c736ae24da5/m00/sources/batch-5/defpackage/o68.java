package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class o68 {
    public static final ColorDrawable a = new ColorDrawable(0);

    public static Drawable a(Drawable drawable, h76 h76Var, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint = bitmapDrawable.getPaint();
            h76Var.getClass();
            w66 w66Var = new w66(resources, bitmap, paint);
            b(w66Var, h76Var);
            return w66Var;
        }
        if (drawable instanceof NinePatchDrawable) {
            g76 g76Var = new g76((NinePatchDrawable) drawable);
            b(g76Var, h76Var);
            return g76Var;
        }
        if (!(drawable instanceof ColorDrawable)) {
            g12.u("WrappingUtils", "Don't know how to round that drawable: %s", new Object[]{drawable});
            return drawable;
        }
        x66 x66Var = new x66(((ColorDrawable) drawable).getColor());
        b(x66Var, h76Var);
        return x66Var;
    }

    public static void b(v66 v66Var, h76 h76Var) {
        h76Var.getClass();
        v66Var.i();
        v66Var.s(h76Var.b);
        v66Var.r();
        v66Var.b();
        v66Var.p();
        v66Var.f(h76Var.d);
        v66Var.l();
    }

    public static Drawable c(Drawable drawable, h76 h76Var, Resources resources) {
        try {
            ej2.z();
            if (drawable != null && h76Var != null && h76Var.a == 2) {
                if (!(drawable instanceof af2)) {
                    return a(drawable, h76Var, resources);
                }
                rl1 rl1Var = (af2) drawable;
                while (true) {
                    Object objO = rl1Var.o();
                    if (objO == rl1Var || !(objO instanceof rl1)) {
                        break;
                        break;
                    }
                    rl1Var = (rl1) objO;
                }
                rl1Var.k(a(rl1Var.k(a), h76Var, resources));
                return drawable;
            }
            return drawable;
        } finally {
            ej2.z();
        }
    }

    public static Drawable d(Drawable drawable, h76 h76Var) {
        try {
            ej2.z();
            if (drawable != null && h76Var != null && h76Var.a == 1) {
                d76 d76Var = new d76(drawable);
                b(d76Var, h76Var);
                d76Var.F = h76Var.c;
                d76Var.invalidateSelf();
                return d76Var;
            }
            return drawable;
        } finally {
            ej2.z();
        }
    }

    public static Drawable e(Drawable drawable, md6 md6Var) {
        ej2.z();
        if (drawable == null || md6Var == null) {
            ej2.z();
            return drawable;
        }
        jd6 jd6Var = new jd6(drawable, md6Var);
        ej2.z();
        return jd6Var;
    }
}

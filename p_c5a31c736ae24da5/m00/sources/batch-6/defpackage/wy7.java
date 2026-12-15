package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class wy7 extends sn2 {
    public static boolean l = true;
    public static boolean m = true;
    public static boolean n = true;
    public static boolean o = true;

    public void E(View view, int i, int i2, int i3, int i4) {
        if (n) {
            try {
                l16.w(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                n = false;
            }
        }
    }

    public void F(View view, int i) {
        if (Build.VERSION.SDK_INT != 28) {
            if (o) {
                try {
                    view.setTransitionVisibility(i);
                    return;
                } catch (NoSuchMethodError unused) {
                    o = false;
                    return;
                }
            }
            return;
        }
        if (!sn2.k) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                sn2.j = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            sn2.k = true;
        }
        Field field = sn2.j;
        if (field != null) {
            try {
                sn2.j.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void G(View view, Matrix matrix) {
        if (l) {
            try {
                l16.x(view, matrix);
            } catch (NoSuchMethodError unused) {
                l = false;
            }
        }
    }

    public void H(ViewGroup viewGroup, Matrix matrix) {
        if (m) {
            try {
                l16.D(viewGroup, matrix);
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
    }
}

package defpackage;

import android.app.Activity;
import android.util.TypedValue;
import android.view.Window;
import expo.modules.notifications.R;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hp1 {
    public static final LinkedHashMap a = new LinkedHashMap();
    public static boolean b;
    public static boolean c;

    public static o66 a(Window window) {
        o66 o66Var = new o66(window, window.getDecorView());
        ((qx4) o66Var.y).S();
        if (b) {
            o66Var.c(1);
        } else {
            o66Var.g(1);
        }
        if (c) {
            o66Var.c(2);
            return o66Var;
        }
        o66Var.g(2);
        return o66Var;
    }

    public static boolean b(Activity activity) {
        return c(activity, R.attr.enforceSystemBarsLightTheme) || (activity.getWindow().getDecorView().getResources().getConfiguration().uiMode & 48) != 32;
    }

    public static boolean c(Activity activity, int i) {
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = a;
        Object objValueOf = linkedHashMap.get(numValueOf);
        if (objValueOf == null) {
            TypedValue typedValue = new TypedValue();
            objValueOf = Boolean.valueOf(activity.getTheme().resolveAttribute(i, typedValue, true) && typedValue.data != 0);
            linkedHashMap.put(numValueOf, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }
}

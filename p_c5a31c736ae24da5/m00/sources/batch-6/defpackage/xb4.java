package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xb4 extends ct3 implements lb4 {
    public static final Method a0;
    public rr5 Z;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                a0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public final void i(jb4 jb4Var, MenuItem menuItem) {
        rr5 rr5Var = this.Z;
        if (rr5Var != null) {
            rr5Var.i(jb4Var, menuItem);
        }
    }

    public final gn1 p(Context context, boolean z) {
        wb4 wb4Var = new wb4(context, z);
        wb4Var.setHoverListener(this);
        return wb4Var;
    }

    public final void y(jb4 jb4Var, mb4 mb4Var) {
        rr5 rr5Var = this.Z;
        if (rr5Var != null) {
            rr5Var.y(jb4Var, mb4Var);
        }
    }
}

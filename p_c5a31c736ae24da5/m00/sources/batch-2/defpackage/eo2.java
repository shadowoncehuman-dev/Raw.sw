package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import com.truecaller.android.sdk.common.TrueException;
import expo.modules.image.ExpoImageViewWrapper;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eo2 implements x26 {
    public final WeakReference x;

    public eo2(WeakReference weakReference) {
        this.x = weakReference;
    }

    public final boolean d(Object obj, Object obj2, h77 h77Var, u21 u21Var) {
        gz2 gz2VarQ;
        Drawable drawable = (Drawable) obj;
        obj2.getClass();
        h77Var.getClass();
        u21Var.getClass();
        boolean z = drawable instanceof fb6;
        fb6 fb6Var = z ? (fb6) drawable : null;
        int intrinsicWidth = fb6Var != null ? fb6Var.a : drawable.getIntrinsicWidth();
        fb6 fb6Var2 = z ? (fb6) drawable : null;
        int intrinsicHeight = fb6Var2 != null ? fb6Var2.b : drawable.getIntrinsicHeight();
        boolean z2 = (obj2 instanceof Uri) && t73.d(((Uri) obj2).getScheme(), "android.resource");
        r23 r23Var = h77Var instanceof r23 ? (r23) h77Var : null;
        if (r23Var != null) {
            if (z2) {
                gz2VarQ = gz2.B;
            } else {
                gz2.y.getClass();
                gz2VarQ = v60.q(u21Var);
            }
            r23Var.A = gz2VarQ;
        }
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.x.get();
        if (expoImageViewWrapper == null) {
            return false;
        }
        mh appContext = expoImageViewWrapper.getAppContext();
        qj8.q(appContext.h, null, null, new do2(expoImageViewWrapper, u21Var, obj2, intrinsicWidth, intrinsicHeight, drawable, appContext, null), 3);
        return false;
    }

    public final boolean k(yn2 yn2Var, Object obj, h77 h77Var) {
        h77Var.getClass();
        if (obj != null) {
            String strA0 = yn2Var != null ? m17.A0(yn2Var.getMessage(), "\n call GlideException#logRootCauses(String) for more detail") : TrueException.TYPE_UNKNOWN_MESSAGE;
            ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.x.get();
            if (expoImageViewWrapper != null) {
                qj8.q(expoImageViewWrapper.getAppContext().h, null, null, new li(expoImageViewWrapper, strA0, null, 15), 3);
            }
            Log.e("ExpoImage", strA0);
            if (yn2Var != null) {
                yn2Var.d("ExpoImage");
            }
        }
        return false;
    }
}

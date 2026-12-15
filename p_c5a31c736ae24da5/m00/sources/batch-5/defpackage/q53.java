package defpackage;

import android.view.View;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q53 implements lw4, LifecycleEventListener {
    public static boolean A;
    public static boolean B;
    public static final q53 x = new q53();
    public static final HashSet y = new HashSet();
    public static WeakReference z = new WeakReference(null);
    public static final boolean C = true;

    public final h48 c(View view, h48 h48Var) {
        view.getClass();
        h48 h48VarK = C ? nw7.k(view, h48Var) : h48Var;
        Iterator it = y.iterator();
        while (it.hasNext()) {
            h48VarK = ((lw4) it.next()).c(view, h48Var);
            h48VarK.getClass();
        }
        return h48VarK;
    }

    public final void onHostDestroy() {
        View view = (View) z.get();
        if (A && view != null) {
            WeakHashMap weakHashMap = nw7.a;
            fw7.c(view, null);
            A = false;
            z.clear();
        }
        B = false;
    }

    public final void onHostPause() {
    }

    public final void onHostResume() {
    }
}

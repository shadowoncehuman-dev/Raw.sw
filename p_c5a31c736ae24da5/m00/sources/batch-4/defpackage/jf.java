package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jf {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return o5.m(activity);
    }

    public static OnBackInvokedCallback b(Object obj, qf qfVar) {
        Objects.requireNonNull(qfVar);
        hf hfVar = new hf(0, qfVar);
        o5.w(o5.n(obj), hfVar);
        return hfVar;
    }

    public static void c(Object obj, Object obj2) {
        o5.x(o5.n(obj), o5.k(obj2));
    }
}

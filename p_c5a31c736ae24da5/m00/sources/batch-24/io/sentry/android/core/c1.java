package io.sentry.android.core;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c1 {
    public final WeakReference a;
    public final WeakReference b;

    public c1(Activity activity, p2 p2Var) {
        this.a = new WeakReference(activity);
        this.b = new WeakReference(p2Var);
    }
}

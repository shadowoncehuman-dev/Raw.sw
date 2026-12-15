package io.sentry.android.core.performance;

import android.os.Build;
import android.os.Looper;
import io.sentry.o1;
import io.sentry.v1;
import io.sentry.y4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public final String a;
    public y4 b = null;
    public y4 c = null;
    public o1 d = null;
    public o1 e = null;

    public a(String str) {
        this.a = str;
    }

    public static o1 a(o1 o1Var, String str, y4 y4Var) {
        o1 o1VarD = o1Var.d(str, y4Var, v1.SENTRY);
        Thread thread = Looper.getMainLooper().getThread();
        io.sentry.android.core.internal.util.f fVar = io.sentry.android.core.internal.util.f.a;
        o1VarD.j(Long.valueOf(Build.VERSION.SDK_INT >= 36 ? thread.threadId() : thread.getId()), "thread.id");
        o1VarD.j("main", "thread.name");
        Boolean bool = Boolean.TRUE;
        o1VarD.j(bool, "ui.contributes_to_ttid");
        o1VarD.j(bool, "ui.contributes_to_ttfd");
        return o1VarD;
    }
}

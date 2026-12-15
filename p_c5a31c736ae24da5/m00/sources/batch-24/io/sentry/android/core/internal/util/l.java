package io.sentry.android.core.internal.util;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.android.core.o0;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l {
    public static final Charset g = Charset.forName("UTF-8");
    public final Context a;
    public final o0 b;
    public final ILogger c;
    public final String[] d;
    public final String[] e;
    public final Runtime f;

    public l(Context context, ILogger iLogger, o0 o0Var) {
        Runtime runtime = Runtime.getRuntime();
        this.a = context;
        io.sentry.util.c.s(o0Var, "The BuildInfoProvider is required.");
        this.b = o0Var;
        io.sentry.util.c.s(iLogger, "The Logger is required.");
        this.c = iLogger;
        this.d = new String[]{"/sbin/su", "/data/local/xbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/bin/su", "/system/app/Superuser.apk", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"};
        this.e = new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"};
        io.sentry.util.c.s(runtime, "The Runtime is required.");
        this.f = runtime;
    }
}

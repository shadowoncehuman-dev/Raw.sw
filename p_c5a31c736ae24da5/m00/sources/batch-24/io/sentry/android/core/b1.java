package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.ILogger;
import io.sentry.o3;
import io.sentry.r5;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b1 extends FileObserver {
    public final String a;
    public final o3 b;
    public final ILogger c;
    public final long d;

    public b1(String str, o3 o3Var, ILogger iLogger, long j) {
        super(str);
        this.a = str;
        this.b = o3Var;
        io.sentry.util.c.s(iLogger, "Logger is required.");
        this.c = iLogger;
        this.d = j;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str == null || i != 8) {
            return;
        }
        r5 r5Var = r5.DEBUG;
        Integer numValueOf = Integer.valueOf(i);
        String str2 = this.a;
        ILogger iLogger = this.c;
        iLogger.t(r5Var, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", numValueOf, str2, str);
        io.sentry.l0 l0VarF = io.sentry.util.c.f(new a1(this.d, iLogger));
        StringBuilder sbM = bv0.m(str2);
        sbM.append(File.separator);
        sbM.append(str);
        String string = sbM.toString();
        o3 o3Var = this.b;
        o3Var.getClass();
        o3Var.b(new File(string), l0VarF);
    }
}

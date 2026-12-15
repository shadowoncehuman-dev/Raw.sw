package io.sentry;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a0 {
    public final g1 a;
    public final ILogger b;
    public final long c;
    public final k7 d;

    public a0(g1 g1Var, ILogger iLogger, long j, int i) {
        this.a = g1Var;
        this.b = iLogger;
        this.c = j;
        this.d = new k7(new j(i));
    }

    public abstract boolean a(String str);

    public abstract void b(File file, l0 l0Var);
}

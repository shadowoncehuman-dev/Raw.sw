package defpackage;

import expo.modules.appmetrics.storage.MetricsDatabase;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jn4 {
    public final String a;
    public final Object b;
    public final Object c;
    public volatile Object d;

    public jn4(MetricsDatabase metricsDatabase, nv0 nv0Var, sn4 sn4Var, String str) {
        nv0Var.getClass();
        str.getClass();
        this.b = metricsDatabase;
        this.c = nv0Var;
        this.a = str;
        this.d = sn4Var;
    }

    public jn4(String str, rr5 rr5Var, Function1 function1, nv0 nv0Var) {
        this.a = str;
        this.b = function1;
        this.c = new Object();
    }
}

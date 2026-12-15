package io.sentry;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l7 implements l2 {
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final io.sentry.protocol.w G;
    public ConcurrentHashMap H;
    public final io.sentry.protocol.w x;
    public final String y;
    public final String z;

    public l7(io.sentry.protocol.w wVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, io.sentry.protocol.w wVar2, String str8) {
        this.x = wVar;
        this.y = str;
        this.z = str2;
        this.A = str3;
        this.B = str4;
        this.C = str5;
        this.D = str6;
        this.F = str7;
        this.G = wVar2;
        this.E = str8;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("trace_id").v(iLogger, this.x);
        n3Var.y("public_key").d(this.y);
        String str = this.z;
        if (str != null) {
            n3Var.y("release").d(str);
        }
        String str2 = this.A;
        if (str2 != null) {
            n3Var.y("environment").d(str2);
        }
        String str3 = this.B;
        if (str3 != null) {
            n3Var.y("user_id").d(str3);
        }
        String str4 = this.C;
        if (str4 != null) {
            n3Var.y("transaction").d(str4);
        }
        String str5 = this.D;
        if (str5 != null) {
            n3Var.y("sample_rate").d(str5);
        }
        String str6 = this.E;
        if (str6 != null) {
            n3Var.y("sample_rand").d(str6);
        }
        String str7 = this.F;
        if (str7 != null) {
            n3Var.y("sampled").d(str7);
        }
        io.sentry.protocol.w wVar = this.G;
        if (wVar != null) {
            n3Var.y("replay_id").v(iLogger, wVar);
        }
        ConcurrentHashMap concurrentHashMap = this.H;
        if (concurrentHashMap != null) {
            for (String str8 : concurrentHashMap.keySet()) {
                e.a(this.H, str8, n3Var, str8, iLogger);
            }
        }
        n3Var.j();
    }
}

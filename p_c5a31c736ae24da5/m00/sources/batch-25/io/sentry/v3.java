package io.sentry;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v3 implements l2 {
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public boolean G;
    public String H;
    public String J;
    public String K;
    public String L;
    public final ArrayList M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public Date W;
    public final Map X;
    public ConcurrentHashMap Z;
    public final File x;
    public final Callable y;
    public int z;
    public List I = new ArrayList();
    public String Y = null;
    public String A = Locale.getDefault().toString();

    public v3(File file, Date date, ArrayList arrayList, String str, String str2, String str3, String str4, int i, String str5, Callable callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map map) {
        this.x = file;
        this.W = date;
        this.H = str5;
        this.y = callable;
        this.z = i;
        this.B = str6 == null ? "" : str6;
        this.C = str7 == null ? "" : str7;
        this.F = str8 != null ? str8 : "";
        this.G = bool != null ? bool.booleanValue() : false;
        this.J = str9 != null ? str9 : "0";
        this.D = "";
        this.E = "android";
        this.K = "android";
        this.L = str10 != null ? str10 : "";
        this.M = arrayList;
        this.N = str.isEmpty() ? "unknown" : str;
        this.O = str4;
        this.P = "";
        this.Q = str11 != null ? str11 : "";
        this.R = str2;
        this.S = str3;
        this.T = io.sentry.config.a.n();
        this.U = str12 != null ? str12 : "production";
        this.V = str13;
        if (!str13.equals("normal") && !this.V.equals("timeout") && !this.V.equals("backgrounded")) {
            this.V = "normal";
        }
        this.X = map;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("android_api_level").v(iLogger, Integer.valueOf(this.z));
        n3Var.y("device_locale").v(iLogger, this.A);
        n3Var.y("device_manufacturer").d(this.B);
        n3Var.y("device_model").d(this.C);
        n3Var.y("device_os_build_number").d(this.D);
        n3Var.y("device_os_name").d(this.E);
        n3Var.y("device_os_version").d(this.F);
        n3Var.y("device_is_emulator").i(this.G);
        n3Var.y("architecture").v(iLogger, this.H);
        n3Var.y("device_cpu_frequencies").v(iLogger, this.I);
        n3Var.y("device_physical_memory_bytes").d(this.J);
        n3Var.y("platform").d(this.K);
        n3Var.y("build_id").d(this.L);
        n3Var.y("transaction_name").d(this.N);
        n3Var.y("duration_ns").d(this.O);
        n3Var.y("version_name").d(this.Q);
        n3Var.y("version_code").d(this.P);
        ArrayList arrayList = this.M;
        if (!arrayList.isEmpty()) {
            n3Var.y("transactions").v(iLogger, arrayList);
        }
        n3Var.y("transaction_id").d(this.R);
        n3Var.y("trace_id").d(this.S);
        n3Var.y("profile_id").d(this.T);
        n3Var.y("environment").d(this.U);
        n3Var.y("truncation_reason").d(this.V);
        if (this.Y != null) {
            n3Var.y("sampled_profile").d(this.Y);
        }
        String strF = n3Var.f();
        n3Var.n("");
        n3Var.y("measurements").v(iLogger, this.X);
        n3Var.n(strF);
        n3Var.y("timestamp").v(iLogger, this.W);
        ConcurrentHashMap concurrentHashMap = this.Z;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.Z, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}

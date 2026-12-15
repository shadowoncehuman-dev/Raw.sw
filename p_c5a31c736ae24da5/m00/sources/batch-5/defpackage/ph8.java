package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ph8 extends lj8 {
    public static final Pair X = new Pair("", 0L);
    public SharedPreferences A;
    public SharedPreferences B;
    public gj1 C;
    public final py6 D;
    public final cj2 E;
    public String F;
    public boolean G;
    public long H;
    public final py6 I;
    public final jh8 J;
    public final cj2 K;
    public final r57 L;
    public final jh8 M;
    public final py6 N;
    public final py6 O;
    public boolean P;
    public final jh8 Q;
    public final jh8 R;
    public final py6 S;
    public final cj2 T;
    public final cj2 U;
    public final py6 V;
    public final r57 W;

    public ph8(ni8 ni8Var) {
        super(ni8Var);
        this.I = new py6(this, "session_timeout", 1800000L);
        this.J = new jh8(this, "start_new_session", true);
        this.N = new py6(this, "last_pause_time", 0L);
        this.O = new py6(this, "session_id", 0L);
        this.K = new cj2(this, "non_personalized_ads");
        this.L = new r57(this, "last_received_uri_timestamps_by_source");
        this.M = new jh8(this, "allow_remote_dynamite", false);
        this.D = new py6(this, "first_open_time", 0L);
        lq7.i("app_install_time");
        this.E = new cj2(this, "app_instance_id");
        this.Q = new jh8(this, "app_backgrounded", false);
        this.R = new jh8(this, "deep_link_retrieval_complete", false);
        this.S = new py6(this, "deep_link_retrieval_attempts", 0L);
        this.T = new cj2(this, "firebase_feature_rollouts");
        this.U = new cj2(this, "deferred_attribution_cache");
        this.V = new py6(this, "deferred_attribution_cache_timestamp", 0L);
        this.W = new r57(this, "default_event_parameters");
    }

    public final boolean h1() {
        return true;
    }

    public final SharedPreferences k1() {
        f1();
        i1();
        lq7.l(this.A);
        return this.A;
    }

    public final SharedPreferences l1() {
        f1();
        i1();
        if (this.B == null) {
            ni8 ni8Var = (ni8) ((ko8) this).y;
            String strValueOf = String.valueOf(ni8Var.x.getPackageName());
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            a20 a20Var = yg8Var.L;
            String strConcat = strValueOf.concat("_preferences");
            a20Var.c(strConcat, "Default prefs file");
            this.B = ni8Var.x.getSharedPreferences(strConcat, 0);
        }
        return this.B;
    }

    public final SparseArray m1() {
        Bundle bundleV = this.L.V();
        int[] intArray = bundleV.getIntArray("uriSources");
        long[] longArray = bundleV.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < intArray.length; i++) {
            sparseArray.put(intArray[i], Long.valueOf(longArray[i]));
        }
        return sparseArray;
    }

    public final uj8 n1() {
        f1();
        return uj8.c(k1().getInt("consent_source", 100), k1().getString("consent_settings", "G1"));
    }

    public final boolean o1(xn8 xn8Var) {
        f1();
        String string = k1().getString("stored_tcf_param", "");
        String strA = xn8Var.a();
        if (strA.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = k1().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        return true;
    }

    public final void p1(boolean z) {
        f1();
        yg8 yg8Var = ((ni8) ((ko8) this).y).C;
        ni8.g(yg8Var);
        yg8Var.L.c(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = k1().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final boolean q1(long j) {
        return j - this.I.d() > this.N.d();
    }
}

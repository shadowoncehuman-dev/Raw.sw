package defpackage;

import android.os.Bundle;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xo7 {
    public static final z47 r = new z47(new vm5(8));
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final JSONObject h;
    public final JSONObject i;
    public final yo7 j;
    public final zo7 k;
    public final zo7 l;
    public final double m;
    public final Date n;
    public final int o;
    public final Date p;
    public final Date q;

    public xo7(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, JSONObject jSONObject, JSONObject jSONObject2, yo7 yo7Var, zo7 zo7Var, zo7 zo7Var2, double d, Date date, int i2, Date date2, Date date3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = i;
        this.h = jSONObject;
        this.i = jSONObject2;
        this.j = yo7Var;
        this.k = zo7Var;
        this.l = zo7Var2;
        this.m = d;
        this.n = date;
        this.o = i2;
        this.p = date2;
        this.q = date3;
    }

    public static xo7 a(xo7 xo7Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, double d, JSONObject jSONObject, JSONObject jSONObject2, yo7 yo7Var, zo7 zo7Var, zo7 zo7Var2, Date date, Date date2, Date date3, int i) {
        return new xo7((i & 1) != 0 ? xo7Var.a : z, (i & 2) != 0 ? xo7Var.b : z2, (i & 4) != 0 ? xo7Var.c : z3, (i & 8) != 0 ? xo7Var.d : z4, (i & 16) != 0 ? xo7Var.e : z5, (i & 64) != 0 ? xo7Var.f : true, xo7Var.g, (i & 256) != 0 ? xo7Var.h : jSONObject, (i & 512) != 0 ? xo7Var.i : jSONObject2, (i & 1024) != 0 ? xo7Var.j : yo7Var, (i & 2048) != 0 ? xo7Var.k : zo7Var, (i & 4096) != 0 ? xo7Var.l : zo7Var2, (i & 32) != 0 ? xo7Var.m : d, (i & 8192) != 0 ? xo7Var.n : date, xo7Var.o + 1, (i & 16384) != 0 ? xo7Var.p : date2, (i & 32768) != 0 ? xo7Var.q : date3);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isStartupProcedureRunning", this.a);
        bundle.putBoolean("isUpdateAvailable", this.b);
        bundle.putBoolean("isUpdatePending", this.c);
        bundle.putBoolean("isChecking", this.d);
        bundle.putBoolean("isDownloading", this.e);
        bundle.putBoolean("isRestarting", this.f);
        bundle.putInt("restartCount", this.g);
        bundle.putInt("sequenceNumber", this.o);
        bundle.putDouble("downloadProgress", this.m);
        JSONObject jSONObject = this.h;
        if (jSONObject != null) {
            bundle.putString("latestManifestString", jSONObject.toString());
        }
        JSONObject jSONObject2 = this.i;
        if (jSONObject2 != null) {
            bundle.putString("downloadedManifestString", jSONObject2.toString());
        }
        z47 z47Var = r;
        yo7 yo7Var = this.j;
        if (yo7Var != null) {
            Bundle bundle2 = new Bundle();
            String str = ((SimpleDateFormat) z47Var.getValue()).format(yo7Var.a);
            str.getClass();
            bundle2.putString("commitTime", str);
            bundle.putBundle("rollback", bundle2);
        }
        zo7 zo7Var = this.k;
        if (zo7Var != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("message", zo7Var.a);
            bundle.putBundle("checkError", bundle3);
        }
        zo7 zo7Var2 = this.l;
        if (zo7Var2 != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putString("message", zo7Var2.a);
            bundle.putBundle("downloadError", bundle4);
        }
        Date date = this.n;
        if (date != null) {
            bundle.putString("lastCheckForUpdateTimeString", ((SimpleDateFormat) z47Var.getValue()).format(date));
        }
        return bundle;
    }

    public final LinkedHashMap c() {
        LinkedHashMap linkedHashMapV = x14.V(new Pair[]{new Pair("isStartupProcedureRunning", Boolean.valueOf(this.a)), new Pair("isUpdateAvailable", Boolean.valueOf(this.b)), new Pair("isUpdatePending", Boolean.valueOf(this.c)), new Pair("isChecking", Boolean.valueOf(this.d)), new Pair("isDownloading", Boolean.valueOf(this.e)), new Pair("isRestarting", Boolean.valueOf(this.f)), new Pair("restartCount", Integer.valueOf(this.g)), new Pair("downloadProgress", Double.valueOf(this.m)), new Pair("sequenceNumber", Integer.valueOf(this.o))});
        JSONObject jSONObject = this.h;
        if (jSONObject != null) {
            linkedHashMapV.put("latestManifest", jSONObject);
        }
        JSONObject jSONObject2 = this.i;
        if (jSONObject2 != null) {
            linkedHashMapV.put("downloadedManifest", jSONObject2);
        }
        yo7 yo7Var = this.j;
        if (yo7Var != null) {
            String str = ((SimpleDateFormat) r.getValue()).format(yo7Var.a);
            str.getClass();
            linkedHashMapV.put("rollback", y14.R(new Pair("commitTime", str)));
        }
        zo7 zo7Var = this.k;
        if (zo7Var != null) {
            linkedHashMapV.put("checkError", y14.R(new Pair("message", zo7Var.a)));
        }
        zo7 zo7Var2 = this.l;
        if (zo7Var2 != null) {
            linkedHashMapV.put("downloadError", y14.R(new Pair("message", zo7Var2.a)));
        }
        Date date = this.n;
        if (date != null) {
            linkedHashMapV.put("lastCheckForUpdateTime", date);
        }
        Date date2 = this.p;
        if (date2 != null) {
            linkedHashMapV.put("downloadStartTime", Long.valueOf(date2.getTime()));
        }
        Date date3 = this.q;
        if (date3 != null) {
            linkedHashMapV.put("downloadFinishTime", Long.valueOf(date3.getTime()));
        }
        return linkedHashMapV;
    }
}

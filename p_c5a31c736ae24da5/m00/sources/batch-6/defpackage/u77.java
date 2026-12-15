package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u77 implements il8 {
    public final Object x;

    public u77() {
        this.x = new s77();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [lj8] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r2v15, types: [yg8] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [lj8, yg8] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public void a(int i, Throwable th, byte[] bArr) {
        JSONException e;
        ?? r2;
        ?? r16;
        int i2 = i;
        ni8 ni8Var = (ni8) this.x;
        yg8 yg8Var = ni8Var.C;
        if (i2 == 200 || i2 == 204) {
            if (th == null) {
                ph8 ph8Var = ni8Var.B;
                ni8.e(ph8Var);
                ph8Var.R.b(true);
                if (bArr != null || bArr.length == 0) {
                    ni8.g(yg8Var);
                    yg8Var.K.b("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        ni8.g(yg8Var);
                        yg8Var.K.b("Deferred Deep Link is empty.");
                        return;
                    }
                    String strOptString2 = jSONObject.optString("gclid", "");
                    String strOptString3 = jSONObject.optString("gbraid", "");
                    String strOptString4 = jSONObject.optString("gad_source", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    Bundle bundle = new Bundle();
                    qp8 qp8Var = ni8Var.F;
                    ni8.e(qp8Var);
                    ni8 ni8Var2 = (ni8) ((ko8) qp8Var).y;
                    ?? IsEmpty = TextUtils.isEmpty(strOptString);
                    try {
                        if (IsEmpty != 0) {
                            r16 = yg8Var;
                        } else {
                            Context context = ni8Var2.x;
                            IsEmpty = yg8Var;
                            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                            r16 = IsEmpty;
                            if (listQueryIntentActivities != null) {
                                r16 = IsEmpty;
                                if (!listQueryIntentActivities.isEmpty()) {
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        bundle.putString("gbraid", strOptString3);
                                    }
                                    if (!TextUtils.isEmpty(strOptString4)) {
                                        bundle.putString("gad_source", strOptString4);
                                    }
                                    bundle.putString("gclid", strOptString2);
                                    bundle.putString("_cis", "ddp");
                                    ni8Var.J.n1("auto", "_cmp", bundle);
                                    if (TextUtils.isEmpty(strOptString)) {
                                        return;
                                    }
                                    try {
                                        SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                        editorEdit.putString("deeplink", strOptString);
                                        editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                                        if (editorEdit.commit()) {
                                            Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                            Context context2 = ni8Var2.x;
                                            if (Build.VERSION.SDK_INT < 34) {
                                                context2.sendBroadcast(intent);
                                                return;
                                            } else {
                                                a44.k(context2, intent, a44.d(a44.c(a44.b())));
                                                return;
                                            }
                                        }
                                        return;
                                    } catch (RuntimeException e2) {
                                        yg8 yg8Var2 = ((ni8) ((ko8) qp8Var).y).C;
                                        ni8.g(yg8Var2);
                                        yg8Var2.D.c(e2, "Failed to persist Deferred Deep Link. exception");
                                        return;
                                    }
                                }
                            }
                        }
                        ni8.g(r16);
                        r2 = r16;
                        try {
                            r2.G.e(strOptString2, strOptString3, strOptString, "Deferred Deep Link validation failed. gclid, gbraid, deep link");
                            return;
                        } catch (JSONException e3) {
                            e = e3;
                            ni8.g(r2);
                            r2.D.c(e, "Failed to parse the Deferred Deep Link response. exception");
                            return;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        r2 = IsEmpty;
                        ni8.g(r2);
                        r2.D.c(e, "Failed to parse the Deferred Deep Link response. exception");
                        return;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    r2 = yg8Var;
                }
            }
        } else if (i2 == 304) {
            i2 = 304;
            if (th == null) {
                ph8 ph8Var2 = ni8Var.B;
                ni8.e(ph8Var2);
                ph8Var2.R.b(true);
                if (bArr != null) {
                }
                ni8.g(yg8Var);
                yg8Var.K.b("Deferred Deep Link response empty.");
                return;
            }
        }
        ni8.g(yg8Var);
        yg8Var.G.d(Integer.valueOf(i2), th, "Network Request for Deferred Deep Link failed. response, exception");
    }

    public void b(Exception exc) {
        s77 s77Var = (s77) this.x;
        synchronized (s77Var.a) {
            try {
                if (s77Var.b) {
                    a66.m("Cannot set the error on a completed task.");
                    return;
                }
                s77Var.b = true;
                s77Var.e = exc;
                s77Var.a.notifyAll();
                s77Var.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c() {
        wn8 wn8Var = (wn8) this.x;
        wn8Var.f1();
        ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
        ph8 ph8Var = ni8Var.B;
        ni8.e(ph8Var);
        ni8Var.H.getClass();
        if (ph8Var.q1(System.currentTimeMillis())) {
            ph8 ph8Var2 = ni8Var.B;
            ni8.e(ph8Var2);
            ph8Var2.J.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.L.b("Detected application was in foreground");
                e(System.currentTimeMillis());
            }
        }
    }

    public void d(long j) {
        wn8 wn8Var = (wn8) this.x;
        wn8Var.f1();
        wn8Var.k1();
        ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
        ph8 ph8Var = ni8Var.B;
        ni8.e(ph8Var);
        if (ph8Var.q1(j)) {
            ni8.e(ph8Var);
            ph8Var.J.b(true);
            ni8Var.l().l1();
        }
        ni8.e(ph8Var);
        ph8Var.N.h(j);
        if (ph8Var.J.a()) {
            e(j);
        }
    }

    public void e(long j) {
        wn8 wn8Var = (wn8) this.x;
        wn8Var.f1();
        ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
        if (ni8Var.a()) {
            ph8 ph8Var = ni8Var.B;
            ni8.e(ph8Var);
            ph8Var.N.h(j);
            ni8Var.H.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.c(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j2 = j / 1000;
            Long lValueOf = Long.valueOf(j2);
            fl8 fl8Var = ni8Var.J;
            ni8.f(fl8Var);
            fl8Var.r1(j, lValueOf, "auto", "_sid");
            ni8.e(ph8Var);
            ph8Var.O.h(j2);
            ph8Var.J.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            ni8.f(fl8Var);
            fl8Var.o1(j, bundle, "auto", "_s");
            String strA = ph8Var.T.A();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strA);
            ni8.f(fl8Var);
            fl8Var.o1(j, bundle2, "auto", "_ssr");
        }
    }

    public /* synthetic */ u77(Object obj) {
        this.x = obj;
    }
}

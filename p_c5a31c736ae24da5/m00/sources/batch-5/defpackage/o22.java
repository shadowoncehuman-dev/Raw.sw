package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o22 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ int x;
    public final Object y;

    public o22() {
        this.x = 0;
        this.y = new ArrayDeque(10);
    }

    public void a(Intent intent) {
        ArrayDeque arrayDeque = (ArrayDeque) this.y;
        Bundle bundle = null;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                String string = extras.getString("google.message_id");
                if (string == null) {
                    string = extras.getString("message_id");
                }
                if (!TextUtils.isEmpty(string)) {
                    if (arrayDeque.contains(string)) {
                        return;
                    } else {
                        arrayDeque.add(string);
                    }
                }
                bundle = extras.getBundle("gcm.n.analytics_data");
            }
        } catch (RuntimeException e) {
            Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e);
        }
        if (bundle == null ? false : "1".equals(bundle.getString("google.c.a.e"))) {
            if (bundle != null) {
                if ("1".equals(bundle.getString("google.c.a.tc"))) {
                    w9 w9Var = (w9) l92.d().b(w9.class);
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                    }
                    if (w9Var != null) {
                        String string2 = bundle.getString("google.c.a.c_id");
                        x9 x9Var = (x9) w9Var;
                        if (!gd8.b.contains("fcm")) {
                            hf8 hf8Var = (hf8) x9Var.a.y;
                            hf8Var.a(new ne8(hf8Var, "fcm", "_ln", string2, true));
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("source", "Firebase");
                        bundle2.putString("medium", "notification");
                        bundle2.putString("campaign", string2);
                        x9Var.a("_cmp", bundle2);
                    } else {
                        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                    }
                } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                }
            }
            u53.x("_no", bundle);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048 */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 */
    public void j(me8 me8Var, Bundle bundle) {
        wl8 wl8Var;
        ni8 ni8Var;
        Uri uri;
        fl8 fl8Var = (fl8) this.y;
        try {
            try {
                ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
                yg8 yg8Var = ni8Var2.C;
                ni8.g(yg8Var);
                yg8Var.L.b("onActivityCreated");
                Intent intent = me8Var.z;
                if (intent == null) {
                    ni8Var = (ni8) ((ko8) fl8Var).y;
                } else {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (TextUtils.isEmpty(string)) {
                                uri = null;
                            } else {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        } else {
                            uri = null;
                        }
                    } else {
                        uri = data;
                    }
                    if (uri == null || !uri.isHierarchical()) {
                        ni8Var = (ni8) ((ko8) fl8Var).y;
                    } else {
                        ni8.e(ni8Var2.F);
                        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        String str = ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto";
                        String queryParameter = uri.getQueryParameter("referrer");
                        boolean z = bundle == null;
                        ii8 ii8Var = ni8Var2.D;
                        ni8.g(ii8Var);
                        ii8Var.p1(new ik8(this, z, uri, str, queryParameter));
                        ni8Var = (ni8) ((ko8) fl8Var).y;
                    }
                }
            } catch (RuntimeException e) {
                yg8 yg8Var2 = ((ni8) ((ko8) fl8Var).y).C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "Throwable caught in onActivityCreated");
            }
            wl8Var = ni8Var.I;
        } finally {
            wl8Var = ((ni8) ((ko8) fl8Var).y).I;
            ni8.f(wl8Var);
            wl8Var.o1(me8Var, bundle);
        }
    }

    public void k(me8 me8Var) {
        wl8 wl8Var = ((ni8) ((ko8) ((fl8) this.y)).y).I;
        ni8.f(wl8Var);
        synchronized (wl8Var.J) {
            try {
                if (Objects.equals(wl8Var.E, me8Var)) {
                    wl8Var.E = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((ni8) ((ko8) wl8Var).y).A.u1()) {
            wl8Var.D.remove(Integer.valueOf(me8Var.x));
        }
    }

    public void l(me8 me8Var) {
        ni8 ni8Var = (ni8) ((ko8) ((fl8) this.y)).y;
        wl8 wl8Var = ni8Var.I;
        ni8.f(wl8Var);
        synchronized (wl8Var.J) {
            wl8Var.I = false;
            wl8Var.F = true;
        }
        ni8 ni8Var2 = (ni8) ((ko8) wl8Var).y;
        ni8Var2.H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (ni8Var2.A.u1()) {
            pl8 pl8VarL1 = wl8Var.l1(me8Var);
            wl8Var.B = wl8Var.A;
            wl8Var.A = null;
            ii8 ii8Var = ni8Var2.D;
            ni8.g(ii8Var);
            ii8Var.p1(new fa8(wl8Var, pl8VarL1, jElapsedRealtime));
        } else {
            wl8Var.A = null;
            ii8 ii8Var2 = ni8Var2.D;
            ni8.g(ii8Var2);
            ii8Var2.p1(new ed8(wl8Var, jElapsedRealtime));
        }
        wn8 wn8Var = ni8Var.E;
        ni8.f(wn8Var);
        ni8 ni8Var3 = (ni8) ((ko8) wn8Var).y;
        ni8Var3.H.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        ii8 ii8Var3 = ni8Var3.D;
        ni8.g(ii8Var3);
        ii8Var3.p1(new kn8(wn8Var, jElapsedRealtime2, 1));
    }

    public void m(me8 me8Var) {
        ni8 ni8Var = (ni8) ((ko8) ((fl8) this.y)).y;
        wn8 wn8Var = ni8Var.E;
        ni8.f(wn8Var);
        ni8 ni8Var2 = (ni8) ((ko8) wn8Var).y;
        ni8Var2.H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ii8 ii8Var = ni8Var2.D;
        ni8.g(ii8Var);
        ii8Var.p1(new kn8(wn8Var, jElapsedRealtime, 0));
        wl8 wl8Var = ni8Var.I;
        ni8.f(wl8Var);
        Object obj = wl8Var.J;
        synchronized (obj) {
            wl8Var.I = true;
            if (!Objects.equals(me8Var, wl8Var.E)) {
                synchronized (obj) {
                    wl8Var.E = me8Var;
                    wl8Var.F = false;
                    ni8 ni8Var3 = (ni8) ((ko8) wl8Var).y;
                    if (ni8Var3.A.u1()) {
                        wl8Var.G = null;
                        ii8 ii8Var2 = ni8Var3.D;
                        ni8.g(ii8Var2);
                        ii8Var2.p1(new tl8(wl8Var, 1));
                    }
                }
            }
        }
        ni8 ni8Var4 = (ni8) ((ko8) wl8Var).y;
        if (!ni8Var4.A.u1()) {
            wl8Var.A = wl8Var.G;
            ii8 ii8Var3 = ni8Var4.D;
            ni8.g(ii8Var3);
            ii8Var3.p1(new tl8(wl8Var, 0));
            return;
        }
        wl8Var.p1(me8Var.y, wl8Var.l1(me8Var), false);
        fe8 fe8Var = ((ni8) ((ko8) wl8Var).y).K;
        ni8.d(fe8Var);
        ni8 ni8Var5 = (ni8) ((ko8) fe8Var).y;
        ni8Var5.H.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        ii8 ii8Var4 = ni8Var5.D;
        ni8.g(ii8Var4);
        ii8Var4.p1(new ed8(fe8Var, jElapsedRealtime2));
    }

    public void n(me8 me8Var, Bundle bundle) {
        pl8 pl8Var;
        wl8 wl8Var = ((ni8) ((ko8) ((fl8) this.y)).y).I;
        ni8.f(wl8Var);
        if (!((ni8) ((ko8) wl8Var).y).A.u1() || bundle == null || (pl8Var = (pl8) wl8Var.D.get(Integer.valueOf(me8Var.x))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", pl8Var.c);
        bundle2.putString("name", pl8Var.a);
        bundle2.putString("referrer_name", pl8Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.x) {
            case 0:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    if (Build.VERSION.SDK_INT > 25) {
                        a(intent);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new e(this, 26, intent));
                    }
                    break;
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((hf8) this.y).a(new ue8(this, bundle, activity));
                break;
            default:
                j(me8.b(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((hf8) this.y).a(new df8(this, activity, 4));
                break;
            default:
                k(me8.b(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((hf8) this.y).a(new df8(this, activity, 2));
                break;
            default:
                l(me8.b(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((hf8) this.y).a(new df8(this, activity, 1));
                break;
            default:
                m(me8.b(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                pd8 pd8Var = new pd8();
                ((hf8) this.y).a(new ue8(this, activity, pd8Var));
                Bundle bundleF = pd8Var.f(50L);
                if (bundleF != null) {
                    bundle.putAll(bundleF);
                }
                break;
            default:
                n(me8.b(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.x) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((hf8) this.y).a(new df8(this, activity, 0));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.x) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((hf8) this.y).a(new df8(this, activity, 3));
                break;
        }
    }

    public /* synthetic */ o22(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }
}

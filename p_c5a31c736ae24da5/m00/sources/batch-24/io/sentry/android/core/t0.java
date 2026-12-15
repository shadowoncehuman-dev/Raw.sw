package io.sentry.android.core;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.ILogger;
import io.sentry.r5;
import io.sentry.z6;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t0 implements ILogger {
    public static final t0 y = new t0();
    public Object x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(int i) {
        this("Sentry");
        switch (i) {
            case BinaryTag.INT /* 2 */:
                this.x = new Handler(Looper.getMainLooper());
                break;
            default:
                break;
        }
    }

    public static t0 c(Activity activity, e eVar) {
        if (activity instanceof un0) {
            return new t0(((un0) activity).F.c("sentry_user_feedback_screenshot_picker", new k7(1), new z6(6, eVar)));
        }
        return null;
    }

    public Activity a() {
        WeakReference weakReference = (WeakReference) this.x;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public void b() {
        m7 m7Var = m7.c;
        x7 x7Var = (x7) this.x;
        int i = Build.VERSION.SDK_INT;
        int iB = (i < 33 && (i < 30 || m5.a() < 2)) ? Integer.MAX_VALUE : o5.b();
        n35 n35Var = new n35();
        n35Var.a = o7.a;
        if (i >= 33 || (i >= 30 && m5.a() >= 2)) {
            o5.b();
        }
        n35Var.a = p7.a;
        n35Var.b = iB;
        n35Var.c = false;
        n35Var.d = m7Var;
        x7Var.a(n35Var);
    }

    public void d(Activity activity) {
        WeakReference weakReference = (WeakReference) this.x;
        if (weakReference == null || weakReference.get() != activity) {
            this.x = new WeakReference(activity);
        }
    }

    @Override // io.sentry.ILogger
    public void k(r5 r5Var, Throwable th, String str, Object... objArr) {
        if (objArr.length == 0) {
            m(r5Var, str, th);
        } else {
            m(r5Var, String.format(str, objArr), th);
        }
    }

    @Override // io.sentry.ILogger
    public void m(r5 r5Var, String str, Throwable th) {
        String str2 = (String) this.x;
        int i = l.a[r5Var.ordinal()];
        if (i == 1) {
            Log.i(str2, str, th);
            return;
        }
        if (i == 2) {
            Log.w(str2, str, th);
            return;
        }
        if (i == 3) {
            Log.e(str2, str, th);
        } else if (i != 4) {
            Log.d(str2, str, th);
        } else {
            Log.wtf(str2, str, th);
        }
    }

    @Override // io.sentry.ILogger
    public void t(r5 r5Var, String str, Object... objArr) {
        String str2 = (String) this.x;
        int i = 5;
        if (objArr.length == 0) {
            int i2 = l.a[r5Var.ordinal()];
            if (i2 == 1) {
                i = 4;
            } else if (i2 != 2) {
                i = i2 != 4 ? 3 : 7;
            }
            Log.println(i, str2, str);
            return;
        }
        int i3 = l.a[r5Var.ordinal()];
        if (i3 == 1) {
            i = 4;
        } else if (i3 != 2) {
            i = i3 != 4 ? 3 : 7;
        }
        Log.println(i, str2, String.format(str, objArr));
    }

    @Override // io.sentry.ILogger
    public boolean x(r5 r5Var) {
        return true;
    }

    public /* synthetic */ t0(Object obj) {
        this.x = obj;
    }
}

package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import io.sentry.r5;
import java.nio.charset.Charset;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u2 extends BroadcastReceiver {
    public final io.sentry.g1 a;
    public final SentryAndroidOptions b;
    public final io.sentry.android.core.internal.util.h c = new io.sentry.android.core.internal.util.h(60000L, 0);
    public final char[] d = new char[64];
    public final /* synthetic */ SystemEventsBreadcrumbsIntegration e;

    public u2(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, io.sentry.g1 g1Var, SentryAndroidOptions sentryAndroidOptions) {
        this.e = systemEventsBreadcrumbsIntegration;
        this.a = g1Var;
        this.b = sentryAndroidOptions;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        t2 t2Var;
        Bundle extras;
        int i;
        String action = intent.getAction();
        boolean zEquals = "android.intent.action.BATTERY_CHANGED".equals(action);
        SentryAndroidOptions sentryAndroidOptions = this.b;
        String str = null;
        if (!zEquals) {
            t2Var = null;
        } else {
            if (this.c.a()) {
                return;
            }
            Float fB = y0.b(intent, sentryAndroidOptions);
            t2Var = new t2(fB != null ? Integer.valueOf(fB.intValue()) : null, y0.d(intent, sentryAndroidOptions));
            SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = this.e;
            if (t2Var.equals(systemEventsBreadcrumbsIntegration.I)) {
                return;
            } else {
                systemEventsBreadcrumbsIntegration.I = t2Var;
            }
        }
        io.sentry.g gVar = new io.sentry.g(System.currentTimeMillis());
        gVar.B = "system";
        gVar.D = "device.event";
        if (action != null) {
            int length = action.length();
            char[] cArr = this.d;
            int length2 = cArr.length;
            int i2 = length - 1;
            while (true) {
                if (i2 >= 0) {
                    char cCharAt = action.charAt(i2);
                    if (cCharAt == '.') {
                        str = new String(cArr, length2, cArr.length - length2);
                        break;
                    }
                    if (length2 == 0) {
                        Charset charset = io.sentry.util.q.a;
                        int iLastIndexOf = action.lastIndexOf(".");
                        if (iLastIndexOf >= 0 && action.length() > (i = iLastIndexOf + 1)) {
                            str = action.substring(i);
                            break;
                        }
                        break;
                    }
                    length2--;
                    cArr[length2] = cCharAt;
                    i2--;
                }
                str = action;
                break;
            }
        }
        if (str != null) {
            gVar.d(str, "action");
        }
        if (t2Var != null) {
            Integer num = t2Var.a;
            if (num != null) {
                gVar.d(num, "level");
            }
            Boolean bool = t2Var.b;
            if (bool != null) {
                gVar.d(bool, "charging");
            }
        } else if (sentryAndroidOptions.isEnableSystemEventBreadcrumbsExtras() && (extras = intent.getExtras()) != null && !extras.isEmpty()) {
            HashMap map = new HashMap(extras.size());
            for (String str2 : extras.keySet()) {
                try {
                    Object obj = extras.get(str2);
                    if (obj != null) {
                        map.put(str2, obj.toString());
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().k(r5.ERROR, th, "%s key of the %s action threw an error.", str2, action);
                }
            }
            gVar.d(map, "extras");
        }
        gVar.F = r5.INFO;
        io.sentry.l0 l0Var = new io.sentry.l0();
        l0Var.d(intent, "android:intent");
        this.a.f(gVar, l0Var);
    }
}

package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.HandlerThread;
import io.sentry.l4;
import io.sentry.p4;
import io.sentry.r5;
import java.io.Closeable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SystemEventsBreadcrumbsIntegration implements io.sentry.w1, Closeable, e0 {
    public l4 A;
    public final String[] B;
    public volatile boolean C = false;
    public volatile boolean D = false;
    public volatile IntentFilter E = null;
    public volatile HandlerThread F = null;
    public final AtomicBoolean G = new AtomicBoolean(false);
    public final io.sentry.util.a H = new io.sentry.util.a();
    public t2 I;
    public final Context x;
    public volatile u2 y;
    public SentryAndroidOptions z;

    public SystemEventsBreadcrumbsIntegration(Context context) {
        String[] strArr = {"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext == null ? context : applicationContext;
        this.B = strArr;
    }

    @Override // io.sentry.w1
    public final void Z(SentryAndroidOptions sentryAndroidOptions) {
        this.z = sentryAndroidOptions;
        this.A = l4.a;
        sentryAndroidOptions.getLogger().t(r5.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.z.isEnableSystemEventBreadcrumbs()));
        if (this.z.isEnableSystemEventBreadcrumbs()) {
            h0.B.e(this);
            if (s0.k()) {
                p(this.A, this.z);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        io.sentry.util.a aVar = this.H;
        aVar.e();
        try {
            this.C = true;
            this.E = null;
            if (this.F != null) {
                this.F.quit();
            }
            this.F = null;
            aVar.close();
            h0.B.q(this);
            SentryAndroidOptions sentryAndroidOptions = this.z;
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new p4(11, this));
                } catch (RejectedExecutionException unused) {
                    q(this.z);
                }
            }
            SentryAndroidOptions sentryAndroidOptions2 = this.z;
            if (sentryAndroidOptions2 != null) {
                sentryAndroidOptions2.getLogger().t(r5.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", new Object[0]);
            }
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.e0
    public final void e() {
        if (this.A == null || this.z == null) {
            return;
        }
        this.D = false;
        p(this.A, this.z);
    }

    @Override // io.sentry.android.core.e0
    public final void i() {
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (sentryAndroidOptions == null) {
            return;
        }
        try {
            sentryAndroidOptions.getExecutorService().submit(new p4(11, this));
        } catch (RejectedExecutionException unused) {
            q(this.z);
        }
    }

    public final void p(l4 l4Var, SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs() && !this.C && !this.D && this.y == null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new a2(this, l4Var, sentryAndroidOptions));
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
            }
        }
    }

    public final void q(SentryAndroidOptions sentryAndroidOptions) {
        io.sentry.util.a aVar = this.H;
        aVar.e();
        try {
            this.D = true;
            u2 u2Var = this.y;
            this.y = null;
            aVar.close();
            if (u2Var != null) {
                try {
                    this.x.unregisterReceiver(u2Var);
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().k(r5.ERROR, th, "Failed to unregister SystemEventsBroadcastReceiver", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}

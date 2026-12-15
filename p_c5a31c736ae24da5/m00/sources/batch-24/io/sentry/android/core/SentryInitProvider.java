package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.p5;
import io.sentry.q4;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.z6;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SentryInitProvider extends z0 {
    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryInitProvider.class.getName().equals(providerInfo.authority)) {
            a66.m("An applicationId is required to fulfill the manifest placeholder.");
        } else {
            super.attachInfo(context, providerInfo);
        }
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        boolean zC;
        t0 t0Var = new t0(1);
        Context context = getContext();
        final int i = 0;
        if (context == null) {
            t0Var.t(r5.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return false;
        }
        try {
            Cloneable cloneable = i1.a;
            if (cloneable == null) {
                ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? (ApplicationInfo) s0.d.c(context) : (ApplicationInfo) s0.e.c(context);
                cloneable = applicationInfo != null ? applicationInfo.metaData : null;
            }
            if (cloneable != null) {
                zC = i1.c(cloneable, t0Var, "io.sentry.auto-init", true);
            } else {
                zC = true;
            }
        } catch (Throwable th) {
            t0Var.m(r5.ERROR, "Failed to read auto-init from android manifest metadata.", th);
        }
        if (zC) {
            if (context.getPackageName().endsWith(".test")) {
                try {
                    Iterator<ActivityManager.AppTask> it = ((ActivityManager) context.getSystemService("activity")).getAppTasks().iterator();
                    while (it.hasNext()) {
                        ComponentName component = it.next().getTaskInfo().baseIntent.getComponent();
                        if (component == null || !component.getClassName().equals("androidx.compose.ui.tooling.PreviewActivity")) {
                        }
                    }
                } catch (Throwable unused) {
                }
                d2.b(context, new q4() { // from class: io.sentry.android.core.b2
                    @Override // io.sentry.q4
                    public final void a(SentryAndroidOptions sentryAndroidOptions) {
                        switch (i) {
                            case BinaryTag.BOOLEAN /* 0 */:
                                io.sentry.util.a aVar = d2.b;
                                break;
                            case 1:
                                sentryAndroidOptions.setLogger(io.sentry.react.h.q);
                                break;
                            default:
                                sentryAndroidOptions.setBeforeSend(new z6(16, sentryAndroidOptions.getBeforeSend()));
                                break;
                        }
                    }
                }, t0Var);
                p5.d().a("AutoInit");
            } else {
                d2.b(context, new q4() { // from class: io.sentry.android.core.b2
                    @Override // io.sentry.q4
                    public final void a(SentryAndroidOptions sentryAndroidOptions) {
                        switch (i) {
                            case BinaryTag.BOOLEAN /* 0 */:
                                io.sentry.util.a aVar = d2.b;
                                break;
                            case 1:
                                sentryAndroidOptions.setLogger(io.sentry.react.h.q);
                                break;
                            default:
                                sentryAndroidOptions.setBeforeSend(new z6(16, sentryAndroidOptions.getBeforeSend()));
                                break;
                        }
                    }
                }, t0Var);
                p5.d().a("AutoInit");
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        r4.a();
    }
}

package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import defpackage.gl8;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics c;
    public final hf8 a;
    public ga8 b;

    public FirebaseAnalytics(hf8 hf8Var) {
        lq7.l(hf8Var);
        this.a = hf8Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (c == null) {
                        c = new FirebaseAnalytics(hf8.c(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static gl8 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        hf8 hf8VarC = hf8.c(context, bundle);
        if (hf8VarC == null) {
            return null;
        }
        return new yd8(hf8VarC);
    }

    public final ExecutorService a() {
        ga8 ga8Var;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.b == null) {
                    this.b = new ga8(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                ga8Var = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ga8Var;
    }

    public String getFirebaseInstanceId() {
        try {
            Object obj = p92.m;
            return (String) q23.e(((p92) l92.d().b(q92.class)).c(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        me8 me8VarB = me8.b(activity);
        hf8 hf8Var = this.a;
        hf8Var.getClass();
        hf8Var.a(new pe8(hf8Var, me8VarB, str, str2));
    }
}
